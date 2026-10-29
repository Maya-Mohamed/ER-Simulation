# ER-Simulation
classic Producer–Consumer Problem using the Bounded Buffer pattern to simulate a busy Hospital Emergency Room (ER).

current architecture design

ER-Simulation/
├── src/
│   ├── Hospital.java
│   ├── Patient.java
│   ├── Doctor.java
│   ├── Semaphore.java
│   ├── WaitingRoom.java
│   └── TreatmentRooms.java
└── README.txt

documentation:

initial version:
handles three inputs and rejects texts and numbers less than 1.
implemented ->
input reading and validation logic.
- method1: readPositiveInt reads an integer greater than zero.
- method2: readNonNegativeInt accepts zero as input for patient as it could equal zero.
- main for aking for input and validating it.
----------------------------------------------------------------

Maya — Semaphore.java and TreatmentRooms.java

### Semaphore.java

- the semaphore synchronize doctors across treatment rooms so across our **2** treament rooms only one doctor can be in each one.
- a permit represents an available treatment room. If both rooms are occupied, a doctor must wait for one to become free, but only for the specified time limit.

Implemented a custom semaphore to control access to shared resources in the hospital simulation.

- **Constructor:** Initializes the semaphore with a specified number of available permits and rejects negative values.
- **`acquire()`:** Acquires a permit, waiting until one becomes available if none are free.
- **`tryAcquire(long timeoutMillis)`:** Attempts to acquire a permit within a specified time limit. If no permit becomes available before the timeout expires, it returns `false`. The method recalculates the remaining waiting time after each wait.
- **`release()`:** Releases a permit and notifies waiting threads that a permit may now be available.

The semaphore uses Java's `synchronized`, `wait()`, and `notifyAll()` mechanisms to coordinate concurrent threads safely.

For the hospital simulation, the semaphore can manage the two treatment rooms, with a timeout of 3 seconds for doctors attempting to acquire a room.

-----------------------------------------------------------------------------------

### TreatmentRooms.java

Manages access to the hospital's two treatment rooms using the custom `Semaphore` class.

- **Constructor:** Initializes a semaphore with 2 permits, representing the two available treatment rooms.
- **`tryEnter(long timeoutMillis)`:** Allows a doctor to attempt to acquire a treatment room within a specified time limit. Returns `true` if successful or `false` if the timeout expires.
- **`leave()`:** Releases the permit when a doctor finishes treating a patient, making the room available to another doctor.

**Connection to Semaphore.java:** `TreatmentRooms` uses the custom semaphore to track available rooms and coordinate access between concurrent doctors. The semaphore handles synchronization and waiting, so multiple doctors cannot occupy more than two treatment rooms simultaneously.

**Connection to Doctor.java:** A doctor calls `tryEnter(3000)` before starting treatment. If it returns `true`, the doctor treats the patient and calls `leave()` afterward. If it returns `false`, the doctor returns the patient to the waiting room, as required by the assignment.

---------------------------------------------------------------------------------------------

Person 5 — WaitingRoom.java

Implement a bounded buffer with the capacity specified by the user.	[Assignment]
Allow patients to wait outside when the waiting room is full.	[Assignment]
Allow patients to enter when a seat becomes available.	[Assignment]
Allow doctors to take patients from the waiting room.	[Assignment]
Support putting patients back into the waiting room after a timeout.	[Both] Returning patients is required; the exact queueing implementation is your choice.
Use producer–consumer synchronization and semaphores appropriately.	[Assignment]
Use a FIFO queue to preserve arrival order.	[Implementation choice] A natural bounded-buffer design, consistent with the sample output, but FIFO isn't explicitly stated as a separate requirement.
Decide how doctors wait when the queue is empty.	[Implementation choice] The assignment requires doctors to remain idle until a patient is available, but doesn't prescribe the exact mechanism.

Person 3 — Patient.java

Represent a patient and implement their arrival.	[Assignment]
Handle waiting outside if the waiting room is full.	[Assignment]
Handle entering the waiting room.	[Assignment]
Give each patient an identifier, such as P1, P2, etc.	[Implementation choice] The sample output uses these identifiers.
Coordinate the patient's lifecycle with the doctor and waiting-room classes.	[Both] The interactions are required, but their exact method calls are a design choice.
Print or report when the patient leaves after treatment.	[Assignment] The required output includes patients leaving the hospital; the class responsible for printing it is a design choice.
Decide whether Patient extends Thread or implements Runnable.	[Implementation choice]

Person 4 — Doctor.java

Remain idle until a patient becomes available.	[Assignment]
Take one patient from the waiting room and become assigned to them.	[Assignment]
Attempt to acquire a treatment room within 3 seconds.	[Assignment]
Return the patient to the waiting room if acquisition fails.	[Assignment]
Treat the patient if acquisition succeeds.	[Assignment]
Simulate treatment for a random period.	[Assignment]
Finish treatment and release the treatment room.	[Assignment]
Become available for another patient.	[Assignment]
Decide how to stop safely when no further work remains.	[Implementation choice] The doctor must finish correctly, but the PDF doesn't prescribe a shutdown protocol.
Decide how to handle interruption or a failed requeue operation.	[Implementation choice] This is defensive logic needed to keep the synchronization correct.

Person 1 (Hospital.java)

Read the waiting-room capacity, doctor count, and patient count.	[Assignment]
Validate input and reject invalid values.	[Implementation choice] (done)
Create the requested doctors and patients.	[Assignment]
Create and connect the shared resources.	[Both] Shared resources are required; creating them in Hospital is our chosen architecture.
Start the doctor and patient threads.	[Implementation choice] Necessary for our thread-based design, although the PDF doesn't dictate the exact startup sequence.
Coordinate the end of patient arrivals and doctor shutdown.	[Implementation choice] Needed to make the simulation terminate safely.
Wait for threads to finish using join() or an equivalent mechanism.	[Implementation choice] The assignment requires correct synchronization, not specifically join().
Ensure all required events are displayed.	[Assignment] The PDF explicitly assigns displaying simulation events to Hospital.
Decide whether logging is centralized in Hospital or performed by other classes.	[Implementation choice] Either design can work if the required events are displayed correctly.
Print All patients have been treated. and Simulation completed. after successful completion.	[Both] These exact messages appear in the sample output; ensuring they print at the correct time is necessary for correct behavior.