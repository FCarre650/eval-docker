#!/bin/bash

docker build -t eval-docker:latest .
docker stop instance-8080
docker stop instance-8081
docker stop instance-8082
docker run --rm -d --name instance-8082 --network tor-network -e PORT=8082 -e NEXT_HOST=nobody -e NEXT_PORT=9999 -p 8082:8082 eval-docker:latest
docker run --rm -d --name instance-8081 --network tor-network -e PORT=8081 -e NEXT_HOST=instance-8082 -e NEXT_PORT=8082 -p 8081:8081 eval-docker:latest
docker run --rm -d --name instance-8080 --network tor-network -e PORT=8080 -e NEXT_HOST=instance-8081 -e NEXT_PORT=8081 -p 8080:8080 eval-docker:latest
