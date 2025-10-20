import socket
import threading

# Daftar semua client yang sedang terhubung
clients = []

def broadcast(message, sender_socket=None):
    """Kirim pesan ke semua client yang terhubung"""
    for client in clients:
        if client != sender_socket:  # jangan kirim balik ke pengirim
            try:
                client.send(message)
            except:
                clients.remove(client)

def handle_client(client_socket, addr):
    """Menangani tiap client di thread terpisah"""
    print(f"[NEW CONNECTION] {addr} terhubung.")
    client_socket.send("Selamat datang di Chat Room!\n".encode('utf-8'))

    while True:
        try:
            msg = client_socket.recv(1024)
            if not msg:
                break
            print(f"[{addr}] {msg.decode('utf-8')}")
            broadcast(msg, client_socket)
        except:
            break

    print(f"[DISCONNECT] {addr} terputus.")
    clients.remove(client_socket)
    client_socket.close()

def main():
    server = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
    server.bind(("127.0.0.1", 5555))  # localhost, port 5555
    server.listen()
    print("[SERVER STARTED] Menunggu koneksi...")

    while True:
        client_socket, addr = server.accept()
        clients.append(client_socket)
        thread = threading.Thread(target=handle_client, args=(client_socket, addr))
        thread.start()

if __name__ == "__main__":
    main()