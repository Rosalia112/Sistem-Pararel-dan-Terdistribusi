import socket

client = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
client.connect(('localhost', 9999))

pesan = input("Masukkan pesan untuk server: ")
client.send(pesan.encode())
balasan = client.recv(1024).decode()
print("Balasan dari server:", balasan)

client.close()