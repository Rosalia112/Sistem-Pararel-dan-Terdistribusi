import socket

server = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
server.bind(('localhost', 9999))
server.listen(1)
print("Server siap di port 9999, menunggu client...")

conn, addr = server.accept()
print(f"Terhubung dengan {addr}")
data = conn.recv(1024).decode()
print("Pesan dari client:", data)

balasan = "Pesan diterima oleh server"
conn.send(balasan.encode())

conn.close()
server.close()