FROM quay.io/wildfly/wildfly:31.0.0.Final-jdk17

USER root

ADD https://jdbc.postgresql.org/download/postgresql-42.7.1.jar /tmp/postgresql-42.7.1.jar

COPY target/products-api-1.0-SNAPSHOT.war /opt/jboss/wildfly/standalone/deployments/
COPY wildfly-postgresql-setup.cli /opt/jboss/wildfly/

RUN /opt/jboss/wildfly/bin/jboss-cli.sh --file=/opt/jboss/wildfly/wildfly-postgresql-setup.cli && \
    rm -rf /opt/jboss/wildfly/standalone/configuration/standalone_xml_history && \
    chown -R jboss:jboss /opt/jboss/wildfly/standalone && \
    chmod -R g+rw /opt/jboss/wildfly/standalone

USER jboss

EXPOSE 8080

CMD ["/opt/jboss/wildfly/bin/standalone.sh", "-b", "0.0.0.0"]