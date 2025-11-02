.PHONY: help setup start stop clean logs status build-agent update-agent

# Default Terraform version
TERRAFORM_VERSION ?= $(or $(TF_VERSION),1.13.4)

help: ## Show this help message
	@echo "Jenkins Distributed SSH Setup"
	@echo "============================="
	@grep -E '^[a-zA-Z_-]+:.*?## .*$$' $(MAKEFILE_LIST) | sort | awk 'BEGIN {FS = ":.*?## "}; {printf "\033[36m%-15s\033[0m %s\n", $$1, $$2}'

setup: ## Generate SSH keys and prepare environment
	@echo "🔑 Generating SSH keys..."
	@mkdir -p ssh
	@ssh-keygen -t rsa -b 4096 -f ssh/id_rsa -N "" -C "jenkins-controller" -q
	@chmod 600 ssh/id_rsa
	@chmod 644 ssh/id_rsa.pub
	@echo "✅ SSH keys generated"

build-agent: ## Rebuild agent image with new Terraform version (usage: make build-agent TF_VERSION=1.9.8)
	@echo "🔨 Building agent image with Terraform $(TERRAFORM_VERSION)..."
	@TERRAFORM_VERSION=$(TERRAFORM_VERSION) docker compose build agent
	@echo "✅ Agent image built with Terraform $(TERRAFORM_VERSION)"

update-agent: build-agent ## Rebuild and restart agent with new Terraform version
	@echo "🔄 Restarting agent with new image..."
	@TERRAFORM_VERSION=$(TERRAFORM_VERSION) docker compose up -d agent
	@echo "✅ Agent updated and restarted"

start:  ## Start Jenkins distributed environment
	@if [ -z "$$JENKINS_ADMIN_USER" ] || [ -z "$$JENKINS_ADMIN_PASS" ]; then \
		echo "❌ Error: JENKINS_ADMIN_USER and JENKINS_ADMIN_PASS must be set"; \
		echo "Usage: JENKINS_ADMIN_USER=admin JENKINS_ADMIN_PASS=mypass make start"; \
		exit 1; \
	fi
	@echo "🚀 Starting Jenkins distributed environment..."
	@TERRAFORM_VERSION=$(TERRAFORM_VERSION) docker compose up -d --build
	@echo "✅ Jenkins started at http://localhost:8080"
	@echo "   Login: $$JENKINS_ADMIN_USER / $$JENKINS_ADMIN_PASS"

stop: ## Stop Jenkins environment
	@echo "🛑 Stopping Jenkins environment..."
	@docker compose down

clean: stop ## Clean up everything (containers, volumes, SSH keys)
	@echo "🧹 Cleaning up..."
	@docker compose down -v --remove-orphans
	@rm -rf ssh/
	@echo "✅ Cleanup complete"

logs: ## Show logs from all services
	@docker compose logs -f

status: ## Show status of all containers
	@docker compose ps

scale: ## Scale agents (usage: make scale AGENTS=3)
	@docker compose up -d --scale agent=$(or $(AGENTS),2)
	@echo "✅ Scaled to $(or $(AGENTS),2) agents"