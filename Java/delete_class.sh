
#!/bin/bash

# Get the directory where this script is located
SCRIPT_DIR="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"

# Find and delete all .class files recursively
find "$SCRIPT_DIR" -type f -name "*.class" -delete

echo "All .class files deleted successfully!"
