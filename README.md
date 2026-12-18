# PingWatch

A small uptime monitor. You give it a website URL and it checks every minute whether the site is up.

This is a learning project and it is still in progress. I'm building one small app and then running it in more and more places: on my laptop, in Docker, with Docker Compose, in Kubernetes, and finally on Google Cloud with CI/CD.

## Why I built it

I knew the theory of Docker and Kubernetes but had never used them on a real project. I kept the app small (around 300 lines of Java) so I could spend my time on running and deploying it.

## How it works

1. You add a website with `POST /monitors`.
2. A scheduled job checks every website once a minute.
3. Each result is saved in PostgreSQL, so you can see the history and uptime.
4. The latest status is saved in Redis, so reading it is fast.

## Tech stack

Java 25, Spring Boot 4, Gradle, Spring Web, Spring Data JPA, PostgreSQL, Spring Data Redis, Actuator

## Project structure

```text
src/main/java/com/hamza/pingwatch/
  PingwatchApplication.java
  monitor/    websites to watch
  check/      scheduled checks and history
  status/     latest status in Redis
```

The code is grouped by feature instead of by layer, so everything for one feature is in one folder.

## API

| Method | Path | Description |
|---|---|---|
| POST | /monitors | Add a website to watch |
| GET | /monitors/{id}/status | Latest status, from Redis |
| GET | /monitors/{id}/history | Uptime and number of checks, from PostgreSQL |

## Run it

Instructions will be added as each stage is finished.

## Roadmap

- [ ] Stage 0: build the app (REST API, scheduled checks, PostgreSQL, Redis)
- [ ] Stage 1: Docker by hand (Dockerfile, networks, volumes, multi-stage build)
- [ ] Stage 2: Docker Compose (compose file, env files, healthchecks)
- [ ] Stage 3: Kubernetes on my laptop (deployments, services, config, secrets, probes, ingress)
- [ ] Stage 4: Google Cloud (IAM, Artifact Registry, GKE)
- [ ] Stage 5: CI/CD (dev and qa environments, GitHub Actions)

## What I learned

I'll fill this in at the end of each stage.
