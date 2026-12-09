# SASim: Student Assistant Scholarship Process Simulation

CSMC211 Object-Oriented Programming & Design final project (Java).
A discrete-event simulation of the Ateneo de Naga Student Assistant Scholarship Program, from application to renewal.
It is an educational model built from a CAAO interview, **not** an official university system. Anything CAAO did not
confirm is a configurable assumption (see `SimulationConfig`). All student data is synthetic (RA 10173).

## How to build and run
```bash
mkdir out
javac -d out $(find sasim/src -name "*.java")
java -cp out simulation.Main           # full run + 3 comparisons (same seed)
java -cp out simulation.SanityChecks   # self-checks of the key rules
```
Requires JDK 17 or newer

## Repository guide
| Package | What is in it |
|---|---|
| `actors` | `Person` (abstract) -> `Student`, `Personnel` (abstract) -> `CAAOStaff`, `OfficeHead`; `AcademicRecord`, `FinancialProfile`, `ClassSchedule`, `TimeBlock` |
| `application` | `Application` (abstract) -> `Incoming-`, `Continuing-`, `RenewalApplication`; `DocumentRequirement`, `InterviewEvaluation`, `CommitteeDecision`, `ExamResult`, `AcademicTerm`; enums `ApplicationStatus`, `ApplicantType`, `Rating` |
| `organisation` | `University` (root), `CAAO`, `InstitutionalTestingOffice`, `ScholarshipCommittee`, `ScholarshipProgram`, `Waitlist`, `Office` (abstract) -> `Department` |
| `scholarship` | `StudentAssistant` (role), State pattern (`ScholarState` + `NewlyApproved`, `AwaitingAssignment`, `Assigned`, `Active`, `ForRenewal`, `Terminated`), `Assignment` (association class), `DutySchedule`, `DutySlot`, `DailyTimeRecord`, `AttendanceEntry`, `PerformanceEvaluation` |
| `patterns` | Strategy: `DecisionPolicy`, `WaitlistPolicy`, `AssignmentStrategy`, `AttendanceModel` and their implementations. Factory: `ApplicantFactory` / `SyntheticApplicantFactory` |
| `simulation` | `SimulationEngine`, `SimulationClock`, `AcademicCalendar`, `EventQueue`, `SimEvent`, `SimulationConfig`, `RandomSource`, Observer (`SimulationListener`, `MetricsCollector`, `EventLogger`), `Main`, `SanityChecks` |
| `simulation.events` | `ApplicationsOpenEvent`, `DeadlineEvent`, `CommitteeSessionEvent`, `ResultsReleaseEvent`, `DutyDayEvent`, `MonthEndEvent`, `SemesterEndEvent` |

## Where each OOP idea lives
- **Abstraction / inheritance:** `Person`, `Personnel`, `Application`, `Office`, `SimEvent`
- **Polymorphism:** `Application.isEligible()`, `SimEvent.execute()`, `ScholarState`, every strategy interface
- **Encapsulation:** private state; rules sit next to their data (`AcademicRecord.meetsStanding()`, `ApplicationStatus.canMoveTo()`)
- **Composition vs aggregation:** `Student` owns its record; `ScholarshipProgram` only holds its scholars
- **Patterns:** Strategy (unknown rules), State (scholar lifecycle), Observer (metrics), Factory (synthetic applicants)

## Deliberate differences from the UML mapping
- `ScholarState` also has `onReferral` and `onDutyDay`; `onMonthEnd` takes the date.
- `OfficeHead.confirmFit(letter, proposedSchedule, studentClasses)` and `evaluate(sa, term)` take extra arguments.
- `Office` has `openFrom` (when duty starts). A student's program stands in for "skills" (`Office.acceptsProgram`).
- `ScholarshipCommittee.decide(a, program, today)`; `DecisionPolicy.prioritise()` sets review order (NeedFirst sorts by need).
- `AttendanceModel.simulate(sa, slot, date)` also takes the date.
- `SyntheticApplicantFactory` uses the ITO to issue exam results.
- `SimulationConfig` has extra assumption fields (applicant counts, document/attendance/renewal probabilities).

## Known limits (outside the model)
Appeals, temporary suspension/leave, multi-semester runs, make-up hours, and real holiday calendars are not modelled.
