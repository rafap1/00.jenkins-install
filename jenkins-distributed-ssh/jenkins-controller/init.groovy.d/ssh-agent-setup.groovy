import jenkins.model.*
import hudson.slaves.*
import hudson.plugins.sshslaves.*
import hudson.plugins.sshslaves.verifiers.*

def instance = Jenkins.getInstance()

println "--> setting up SSH agent connection"

// Create SSH agent node with password authentication (simpler)
def launcher = new SSHLauncher(
    "agent",                        // host
    22,                            // port
    null,                          // no credentials for now
    "",                            // JVM options
    "",                            // java path
    "",                            // prefix start slave cmd
    "",                            // suffix start slave cmd
    60,                            // launch timeout
    3,                             // max num retries
    15,                            // retry wait time
    new NonVerifyingKeyVerificationStrategy() // don't verify host key
)

def agentNode = new DumbSlave(
    "ssh-agent",                   // node name
    "/home/jenkins/agent",         // remote directory
    launcher
)

agentNode.setNumExecutors(2)
agentNode.setLabelString("terraform ssh")
agentNode.setMode(Node.Mode.NORMAL)

instance.addNode(agentNode)
instance.save()

println "--> SSH agent node created (manual credential setup required)"