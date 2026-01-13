#!/bin/bash

# Challenge 4: Backup Script
# Creates timestamped backups and maintains a rotation of the last 5 backups.

if [ "$#" -ne 2 ]; then
    echo "Usage: $0 <source_directory> <backup_destination>"
    exit 1
fi

SOURCE_DIR="$1"
BACKUP_DEST="$2"
TIMESTAMP=$(date +"%Y%m%d-%H%M%S")
BACKUP_FILENAME="backup-${TIMESTAMP}.tar.gz"
BACKUP_PATH="${BACKUP_DEST}/${BACKUP_FILENAME}"

# Ensure destination exists
mkdir -p "$BACKUP_DEST"

# Check if source exists
if [ ! -d "$SOURCE_DIR" ]; then
    echo "Error: Source directory '$SOURCE_DIR' does not exist."
    exit 1
fi

echo "Creating backup of $SOURCE_DIR to $BACKUP_PATH..."

# Create compressed tar archive
# Using -P (absolute names) might be risky, usually relative is better.
# We will use -C to change dir to source's parent and archive the directory name.
SOURCE_PARENT=$(dirname "$SOURCE_DIR")
SOURCE_BASE=$(basename "$SOURCE_DIR")

if tar -czf "$BACKUP_PATH" -C "$SOURCE_PARENT" "$SOURCE_BASE" 2>/dev/null; then
    echo "Backup created successfully."
    
    # Print backup size
    # Using du -h (human readable)
    SIZE=$(du -h "$BACKUP_PATH" | cut -f1)
    echo "Backup size: $SIZE"
    
    # Maintenance: Keep only last 5 backups
    echo "Performing maintenance (keeping last 5 backups)..."
    
    # List backup files in destination, sorted by modification time (oldest first),
    # count them, if > 5, delete the oldest ones.
    # ls -tp lists directories with /, grep -v / filters files.
    # ls -t sorts by time, newest first.
    # We want to keep top 5. Remove from 6 onwards.
    
    cd "$BACKUP_DEST"
    ls -t backup-*.tar.gz 2>/dev/null | tail -n +6 | while read -r file; do
        rm "$file"
        echo "Deleted old backup: $file"
    done
    
else
    echo "Error: Backup failed."
    exit 1
fi
