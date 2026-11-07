# Hospital Emergency Room Simulation

A classic Producer–Consumer Problem implementation using the Bounded Buffer pattern to simulate a busy Hospital Emergency Room (ER).

## Project Structure

```
ER-Simulation/
├── src/
│   ├── Hospital.java          - Main simulation controller
│   ├── Patient.java           - Patient thread implementation
│   ├── Doctor.java            - Doctor thread implementation
│   ├── Semaphore.java         - Custom semaphore with timeout support
│   ├── WaitingRoom.java       - Bounded buffer for patient queue
│   └── TreatmentRooms.java    - Treatment room management
└── README.md
```

## Overview

This simulation models an emergency department with:
- A limited waiting room capacity (user-specified)
- Two treatment rooms (fixed)
- Multiple doctors treating patients concurrently
- Patients waiting outside when the waiting room is full
- Doctors attempting to acquire treatment rooms with a 3-second timeout

## Implementation Details

### Hospital.java
Main simulation controller responsible for:
- Reading and validating user input (waiting room capacity, number of doctors, number of patients)
- Creating and initializing doctors, patients, and shared resources
- Managing thread lifecycle (start/join)
- Displaying all simulation events

**Input Validation:**
- Waiting room capacity: must be ≥ 1
- Number of doctors: must be ≥ 1
- Number of patients: must be ≥ 0

### Semaphore.java
Custom semaphore implementation with:
- `acquire()` - Acquires a permit, blocking until one is available
- `tryAcquire(long timeoutMillis)` - Attempts to acquire a permit within a specified time limit
- `release()` - Releases a permit and notifies waiting threads
- `getValue()` - Returns current permit count

The timeout implementation recalculates remaining time after each wait to ensure accurate timeout behavior.

### TreatmentRooms.java
Manages access to the two treatment rooms using the custom semaphore:
- Constructor initializes semaphore with 2 permits
- `tryEnter(long timeoutMillis)` - Attempts to acquire a treatment room within timeout
- `leave()` - Releases the treatment room when treatment completes

### WaitingRoom.java
Bounded buffer implementation for patient queue:
- Uses producer-consumer synchronization with three semaphores:
  - `spaces` - Tracks available waiting room seats
  - `elements` - Tracks patients waiting in the queue
  - `mutex` - Protects queue operations
- FIFO queue (LinkedList) preserves arrival order
- `addpatient()` - Patients enter waiting room (wait outside if full)
- `getnextpatient()` - Doctors retrieve patients (blocks when empty)
- `returnpatient()` - Sends patients back to waiting room after timeout
- `close()` - Signals doctors to stop when all patients have arrived

### Patient.java
Patient thread implementation:
- Each patient has a unique identifier (P1, P2, etc.)
- Attempts to enter waiting room upon arrival
- Waits outside if waiting room is full
- Thread terminates after entering waiting room (doctor handles rest)

### Doctor.java
Doctor thread implementation:
- Waits idle until patient is available in waiting room
- Attempts to acquire treatment room within 3 seconds
- If successful: treats patient for random time (1-3 seconds), releases room
- If timeout: sends patient back to waiting room
- Repeats until all patients treated

## Synchronization Approach

### Waiting Room
- **Producer-Consumer pattern**: Patients produce, doctors consume
- **Bounded buffer**: Limited capacity enforced by semaphore
- **Separate synchronization**: Independent from treatment rooms

### Treatment Rooms
- **Resource management**: Semaphore with 2 permits
- **Timeout mechanism**: 3-second limit for room acquisition
- **No deadlock**: Proper release in finally block ensures permits always returned

## Compilation and Execution

### Prerequisites
- Java JDK 17 or higher

### Compile
```bash
javac -d bin src/*.java
```

### Run
```bash
java -cp bin Hospital
```

### Sample Input
```
Waiting room capacity: 2
Number of doctors: 3
Number of patients: 5
```

### Sample Output
```
Patients arriving:
P1 P2 P3 P4 P5 
P1 arrived
P1 entered the waiting room.
Doctor 1 is assigned to P1
Doctor 1 is trying to acquire a treatment room
Doctor 1 acquired a treatment room
Doctor 1 begins treating P1
...
All patients have been treated.
Simulation completed.
```

## Assignment Requirements Met

✅ Semaphores used for synchronization
✅ Bounded buffer pattern for waiting room
✅ Producer-consumer synchronization
✅ Separate synchronization for waiting room and treatment rooms
✅ Race-condition-free shared resource access
✅ No deadlocks
✅ All required events displayed in output
✅ 3-second timeout for treatment room acquisition
✅ Patients wait outside when waiting room is full
✅ Patients sent back to waiting room if doctor cannot acquire room

## Team Contributions

This was a team project with 4-5 students. Each class was implemented collaboratively with proper understanding of all code components.

## Bug-fix notes
- Fixed missing spaces in timeout messages ("Doctor 1 could not...", "is sending P3 back...").
- "Waiting room is full" check is now atomic (new non-blocking `Semaphore.tryAcquire()`), so the message can no longer be wrong.
- Treatment time now matches this README (1-3 s); timeout and times are named constants in `Doctor.java`.
- `closed` flag is `volatile`; interrupt status is restored in `Doctor`/`Patient`.
- Input handling no longer crashes when input ends early (EOF).
- Removed unused field/method and commented-out code.
