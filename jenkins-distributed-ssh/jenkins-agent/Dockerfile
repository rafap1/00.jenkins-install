FROM openjdk:21-jdk-slim

USER root

# Install SSH server and required packages
RUN apt-get update && apt-get install -y --no-install-recommends \
    openssh-server curl python3 python3-pip git && \
    rm -rf /var/lib/apt/lists/*

# Setup SSH
RUN mkdir /var/run/sshd
RUN useradd -m -s /bin/bash jenkins
RUN mkdir -p /home/jenkins/.ssh
RUN chown jenkins:jenkins /home/jenkins/.ssh
RUN chmod 700 /home/jenkins/.ssh

# Install tenv via APT repository
RUN curl -1sLf 'https://dl.cloudsmith.io/public/tofuutils/tenv/setup.deb.sh' | bash
RUN apt-get update && apt-get install -y tenv

# Install Terraform version
ARG TERRAFORM_VERSION=1.13.4
RUN tenv tf install ${TERRAFORM_VERSION}

# Create system-wide Java symlinks
RUN ln -s /usr/local/openjdk-21/bin/java /usr/local/bin/java
RUN ln -s /usr/local/openjdk-21/bin/javac /usr/local/bin/javac

# Install Google Cloud SDK for jenkins user
USER jenkins
RUN curl https://sdk.cloud.google.com | bash

# Add gcloud to PATH for jenkins user
RUN echo 'export PATH="/home/jenkins/google-cloud-sdk/bin:$PATH"' >> ~/.bashrc

# Create agent directory
RUN mkdir -p /home/jenkins/agent

USER root
EXPOSE 22
CMD ["/usr/sbin/sshd", "-D"]