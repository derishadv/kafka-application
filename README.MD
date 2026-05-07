# Kafka Cricket Score Demo

A Spring Boot application that simulates a live cricket match ball-by-ball, publishing scores to a Kafka topic and consuming them in real time.

---

## Prerequisites

- Java 17+
- Maven
- Python 3
- Docker (optional, if using containerised Kafka)

---

## 1. Start Kafka

```bash
git clone https://github.com/derishadv/kafka.git
cd kafka
sh scripts/start_kafka.sh
```

---

## 2. Create the Kafka Topic

```bash
# Create a virtual environment
python3 -m venv .venv

# Activate it
source .venv/bin/activate

# Install kafka-python
pip install kafka-python

# To Create the topic
python scripts/create_topic.py --name cricket-score-events --partitions 1
```

> The application can also auto-create the topic on startup via `KafkaConfig.java` if it does not already exist.

---

## 3. Run the Application

```bash
mvn clean install spring-boot:run
```

---

## 4. Trigger a Match Simulation

In a separate terminal:

```bash
curl -X POST "http://localhost:8080/scores/cricket?team_a=India&team_b=England"
```

The match simulation starts in the background. Ball-by-ball scores are published to the `cricket-score-events` Kafka topic every 500ms.

The consumer logs each ball to the terminal and the final result:
```
*** SCORE *** : <over> <ball> | <batting> - <run> <wickets> | <teamA> <totalA> | <teamB> <totalB> | <target>
*** MATCH RESULT *** Winner: India | India 187 vs England 165 | Won by 22 runs
```

---

## 5. Stop Kafka

```bash
sh scripts/stop_kafka.sh
```