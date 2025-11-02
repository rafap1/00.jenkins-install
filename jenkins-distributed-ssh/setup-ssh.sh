#!/bin/bash
set -e

echo "Setting up SSH keys for Jenkins distributed setup..."

# Create ssh directory if it doesn't exist
mkdir -p ssh

# Generate SSH key pair (no passphrase for automation)
ssh-keygen -t rsa -b 4096 -f ssh/id_rsa -N "" -C "jenkins-controller"

echo "✅ SSH key pair generated:"
echo "   Private key: ssh/id_rsa (for controller)"
echo "   Public key:  ssh/id_rsa.pub (for agents)"

# Set proper permissions
chmod 600 ssh/id_rsa
chmod 644 ssh/id_rsa.pub

echo "✅ SSH keys ready for Docker Compose setup"