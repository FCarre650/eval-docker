#!/bin/bash
ALL_INSTANCES="instance-8080:8080,instance-8081:8081,instance-8082:8082,instance-8083:8083"

docker build -t eval-docker:latest .
docker stop instance-8080 instance-8081 instance-8082 instance-8083

docker run --rm -d --name instance-8083 --network tor-network \
  -e PORT=8083 \
  -e ALL_INSTANCES=$ALL_INSTANCES \
  -p 8083:8083 eval-docker:latest

docker run --rm -d --name instance-8082 --network tor-network \
  -e PORT=8082 \
  -e ALL_INSTANCES=$ALL_INSTANCES \
  -p 8082:8082 eval-docker:latest

docker run --rm -d --name instance-8081 --network tor-network \
  -e PORT=8081 \
  -e ALL_INSTANCES=$ALL_INSTANCES \
  -p 8081:8081 eval-docker:latest

docker run --rm -d --name instance-8080 --network tor-network \
  -e PORT=8080 \
  -e ALL_INSTANCES=$ALL_INSTANCES \
  -p 8080:8080 eval-docker:latest