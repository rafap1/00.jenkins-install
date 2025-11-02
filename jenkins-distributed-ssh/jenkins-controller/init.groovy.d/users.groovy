import jenkins.model.*
import hudson.security.*

def instance = Jenkins.getInstance()

def adminUser = System.getenv("JENKINS_ADMIN_USER")
def adminPass = System.getenv("JENKINS_ADMIN_PASS")

println "--> creating admin user from environment variables"

def hudsonRealm = new HudsonPrivateSecurityRealm(false)
hudsonRealm.createAccount(adminUser, adminPass)
instance.setSecurityRealm(hudsonRealm)

def strategy = new FullControlOnceLoggedInAuthorizationStrategy()
strategy.setAllowAnonymousRead(false)
instance.setAuthorizationStrategy(strategy)
instance.save()

println "--> created admin user: ${adminUser}"