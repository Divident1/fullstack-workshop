#!/bin/bash


echo "=== User Audit Report ==="

# 1. Total users
# Count lines in /etc/passwd
if [ -f /etc/passwd ]; then
    TOTAL_USERS=$(wc -l < /etc/passwd)
    echo "Total users: $TOTAL_USERS"
else
    echo "Error: /etc/passwd not found."
    exit 1
fi


echo -n "Users with shell access: "
# define patterns to exclude
SHELLS=$(grep -vE '(/bin/false|/sbin/nologin|/usr/sbin/nologin|/dev/null|/bin/sync)' /etc/passwd)
SHELL_COUNT=$(echo "$SHELLS" | wc -l)
echo "$SHELL_COUNT"


echo -n "Users without password: "

if [ -r /etc/shadow ]; then

    NO_PASS_USERS=$(awk -F: '($2 == "") {print $1}' /etc/shadow)
    
    # Check if empty
    if [ -z "$NO_PASS_USERS" ]; then
        echo "0"
    else
        COUNT=$(echo "$NO_PASS_USERS" | wc -l)
        echo "$COUNT"
        echo "$NO_PASS_USERS" | while read -r user; do
            echo "  - $user"
        done
    fi
else
    echo "N/A (Permissions required to read /etc/shadow)"

fi


echo "Last login info for shell users:"

# Extract usernames with shell access
echo "$SHELLS" | cut -d: -f1 | while read -r user; do
    # Try using 'lastlog' (Linux) first, then 'last'.
    if command -v lastlog >/dev/null 2>&1; then
        LOGIN_INFO=$(lastlog -u "$user" | tail -n 1)
        # lastlog output: Username Port From Latest
        # If never logged in: "Never logged in"
        
        if echo "$LOGIN_INFO" | grep -q "Never logged in"; then
             DATE="Never"
        else
             # Date is usually the last fields.
             DATE=$(echo "$LOGIN_INFO" | awk '{print $4, $5, $6, $7, $8}') 
            
        fi
    else
       
        LAST_ENTRY=$(last -n 1 "$user" | head -n 1)
        if [[ -z "$LAST_ENTRY" || "$LAST_ENTRY" == wtmp* ]]; then
             DATE="Never"
        else
            
             DATE=$(echo "$LAST_ENTRY" | awk '{print $4, $5, $6}')
        fi
    fi
    echo "  - $user: $DATE"
done
