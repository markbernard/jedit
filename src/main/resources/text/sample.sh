#!/bin/bash

# Exit immediately if a command fails
set -e

SOURCE_DIR="$1"
BACKUP_DIR="./backups"
TIMESTAMP=$(date +"%Y%m%d_%H%M%S")

# Validate that an argument was provided
if [ -z "$SOURCE_DIR" ]; then
    echo "Usage: $0 <directory_to_backup>"
    exit 1
fi

mkdir -p "$BACKUP_DIR"

# Loop through files and list them
echo "Scanning $SOURCE_DIR for files..."
for FILE in "$SOURCE_DIR"/*; do
    if [ -f "$FILE" ]; then
        echo "Found: $(basename "$FILE")"
    fi
done

# Create a compressed tar archive
ARCHIVE_NAME="$BACKUP_DIR/backup_$TIMESTAMP.tar.gz"
tar -czf "$ARCHIVE_NAME" "$SOURCE_DIR"

echo "Backup complete: $ARCHIVE_NAME"
