FROM jenkins/jenkins:lts-jdk21

USER root
RUN mkdir -p /usr/share/jenkins/ref/init.groovy.d
COPY init.groovy.d/ /usr/share/jenkins/ref/init.groovy.d/

USER jenkins
RUN jenkins-plugin-cli --plugins ssh-slaves ssh-credentials git workflow-aggregator pipeline-stage-view blueocean
ENV JAVA_OPTS="-Djenkins.install.runSetupWizard=false"