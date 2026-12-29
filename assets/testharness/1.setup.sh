#!/bin/bash

export SERVERIP=`hostname -I | cut -f1 -d' '`
echo $SERVERIP

make-ssl-cert generate-default-snakeoil
docker compose up -d
docker ps -a

docker exec gpslogger-ftpd-server bash -c 'echo -e "Passw0rd\nPassw0rd" > /tmp/bobp.txt'
docker exec gpslogger-ftpd-server bash -c 'pure-pw useradd bob -u ftpuser -d /home/ftpusers/bob < /tmp/bobp.txt'
docker exec gpslogger-ftpd-server pure-pw mkdb

echo "----------------------------------------------------------------------"
echo "FTP            : $SERVERIP:21, user1 docker"
echo "FTPS           : $SERVERIP:9921, user1 docker"
echo "SMTP w/ TLS    : $SERVERIP:587 noreply:docker relays to :1025"
echo "SMTP no TLS    : $SERVERIP:525 view on http://$SERVERIP:8025"
echo "UDP            : $SERVERIP:4001"
echo "NextCloud       : http://$SERVERIP:80"
echo "HTTPS          : http://$SERVERIP:8081 and https://$SERVERIP:8443"
echo "SFTP           : sftp://joe:hunter2@$SERVERIP:2999, requires vagrant key"
echo "----------------------------------------------------------------------"
