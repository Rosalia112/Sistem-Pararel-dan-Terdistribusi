import socket
import threading

def receive_messages(client):
    """Menerima pesan dari server secara terus-menerus"""
    while True:
        try:
            message = client.recv(1024).decode('utf-8')
            if not message:
                break
            print(message)
        except:
            print("Koneksi ke server terputus.")
            client.close()
            break

def send_messages(client):
    """Mengirim pesan ke server"""
    while True:
        msg = input('')
        client.send(msg.encode('utf-8'))

def main():
    client = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
    client.connect(("127.0.0.1", 5555))

    # Jalankan dua thread: satu untuk kirim, satu untuk terima pesan
    thread_receive = threading.Thread(target=receive_messages, args=(client,))
    thread_receive.start()

    thread_send = threading.Thread(target=send_messages, args=(client,))
    thread_send.start()

if __name__ == "__main__":
    main()