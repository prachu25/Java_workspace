
import urllib.request

url = "http://backend-container:8000"

response = urllib.request.urlopen(url)

print("Response from Backend:")
print(response.read().decode())
