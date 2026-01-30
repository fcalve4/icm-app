# ICM Calculator

A Spring Boot application that calculates **Independent Chip Model (ICM)** equity for poker tournaments.

This project focuses on correctness, clarity, and backend design rather than UI polish.

---

## What It Does

- Accepts player stacks and payouts  
- Computes ICM equity for each player   
- Designed as a RESTful API

---

## API Overview

Example input:
- Player stacks: `[5000, 3000, 2000]`
- Payouts: `[50, 30, 20]`

Example output:
- Equity percentages per player chip stack based on ICM formula

---

## Running Locally

```bash
./gradlew bootRun
