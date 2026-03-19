# GridHelper Dense Mode Bug Reproducer

Reproducer for https://github.com/FlowingCode/GridHelpers/issues/171

The dense mode checkbox stops working after a frontend build.

## Steps to reproduce

### Working (development mode)

```bash
mvn clean spring-boot:run
```

Open http://localhost:8080, check the **Dense** checkbox — rows become compact.

### Broken (after frontend build)

```bash
mvn clean vaadin:build-frontend spring-boot:run
```

Open http://localhost:8080, check the **Dense** checkbox — nothing happens.
