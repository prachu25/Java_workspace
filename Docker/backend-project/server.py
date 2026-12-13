
from http.server import HTTPServer, BaseHTTPRequestHandler

class MyServer(BaseHTTPRequestHandler):

    def do_GET(self):
        self.send_response(200)
        self.send_header("Content-type", "text/plain")
        self.end_headers()

        self.wfile.write(
            b"Hello! Response from Backend Container."
        )

server = HTTPServer(("0.0.0.0", 8000), MyServer)

print("Backend server running on port 8000")

server.serve_forever()
