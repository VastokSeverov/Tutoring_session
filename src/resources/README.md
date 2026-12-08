# Westside Tutoring Centre — Booking System

## 1. Chosen Product Type
This Java console application is a **Tutoring Session Booking System** for **Westside Tutoring Centre**. Customers enter their name and phone number, pick one or more subjects (**English**, **Mathematics**, or **Korean**), choose a start date and number of sessions, customize each lesson with a delivery format and add-ons, and finish checkout with simulated payment and a printed receipt.


## 2. Main Application Features
* **Customer Validation & Registration:** Collects customer details (`Customer`) and checks that the name is valid and the phone number matches the `+998xxxxxxxxx` format.
* **Subject Selection & Dynamic Pricing:** Offers three subjects (`EnglishLesson`, `MathLesson`, `KoreanLesson`), where each class stores its own base session price, learning focus, and default 60-minute duration.
* **Flexible Lesson Customizations:** Uses `LessonCustomizer` to add delivery formats (`CentreFormat`, Online format) and extras (`StudyMaterials` and other add-ons), updating the lesson description, price, and duration as options are added.
* **Mutually Exclusive Customizations & Branch Selection:** Blocks conflicting delivery formats (so a lesson cannot be both *At our centre* and *Online*) and prevents duplicate add-ons. Picking *At our centre* asks the user to choose a branch (*Chilonzor*, *Yunosobod*, or *Mirzo Ulug'bek*).
* **Undo Last Customization & Discard Option:** Lets users undo their most recent customization step-by-step using `LessonCustomizer.undo()` instead of starting over, or discard the lesson completely before adding it.
* **Multi-Lesson & Multi-Booking Orders:** Lets users put multiple customized `BookingItem` entries (each with 1–20 sessions and its own start date) into one `Booking`, and place multiple bookings in a single run.
* **Real-Time Observer Notifications (`ScreenNotifier` & `SmsNotifier`):** Prints live console updates (`ScreenNotifier`) while picking and customizing lessons, and attaches `SmsNotifier` at checkout to send payment or cancellation messages.
* **Simulated Payment & Printable Receipt (`Receipt`):** Supports **Cash** (rejects insufficient amounts and calculates change), **Debit Card** (checks for a 16-digit card number), and **Apple Pay**, then prints a formatted `Receipt` that implements `Printable`.
* **Crash-Proof Console Input (`InputHelper`):** Checks all menu numbers, ranges, and text inputs so invalid user entries do not crash the program.


## 3. Design Patterns & Architectural Rationale

### Creational Pattern: Simple Factory (`factory.LessonFactory`)
* **Where Used:** `LessonFactory.createLesson(int menuChoice)`
* **Why It Was Chosen:** Creating concrete lesson objects (`EnglishLesson`, `MathLesson`, `KoreanLesson`) directly inside `TutoringApp` would tie the menu code too closely to specific classes. Putting object creation inside `LessonFactory` returns a `SubjectLesson` / `Lesson` from one static method, making it easy to add new subjects later without rewriting the menu logic.

### Structural Pattern: Decorator (`decorator.LessonDecorator` and Concrete Decorators)
* **Where Used:** `LessonDecorator` wrapping `Lesson` with concrete decorators (`CentreFormat`, `StudyMaterials`, and companion add-on decorators), managed through `LessonCustomizer`
* **Why It Was Chosen:** Students can combine different formats and add-ons in any order. Making a separate subclass for every combination would create way too many classes. Wrapping a `Lesson` with decorators lets us stack descriptions, prices, and durations at runtime. It also makes the **Undo** button easy to implement by unwrapping the outer layer, and lets us check active options using `getFormat()` and `hasOption(...)`.

### Behavioral Pattern: Observer (`observer` & `order.Booking`)
* **Where Used:** `Booking` (Subject) notifying subscribed observers (`ScreenNotifier` and `SmsNotifier`)
* **Why It Was Chosen:** Actions during a booking—like selecting a subject, adding or undoing options, paying, or cancelling—need to trigger feedback on different channels. Using the Observer pattern keeps notification logic separate from `Booking` and `LessonCustomizer`, so `ScreenNotifier` can run during setup and `SmsNotifier` can attach at checkout.


## 4. Team Members, Git Usernames & Student IDs

| Student Full Name | Student ID | Git Username | Primary Contributions |
| :--- | :--- | :--- | :--- |
| Abdulazizkhon Saidkulov | 00020615 | `VastokSeverov` | `Main`, `app` (`TutoringApp`), `factory` (`LessonFactory`), `decorator` (`LessonDecorator`, `CentreFormat`, `StudyMaterials`, etc.), `util` (`InputHelper`, `Money`) |
| Mexrangiz Baxramova     | 00021139 | `Mekhrangiz_00021139` | `lesson` (`Lesson`, `SubjectLesson`, `EnglishLesson`, `MathLesson`, `KoreanLesson`) |
| Muxtorov Azamjon        | 00020002 | `Mukhtarov09` | `observer` (`ScreenNotifier`, `SmsNotifier`), `order` (`Booking`, `BookingItem`, `Customer`, `LessonCustomizer`), `payment` (`PaymentMethod`, `CashPayment`, `CardPayment`, `ApplePayPayment`), `receipt` (`Printable`, `Receipt`) |

---

## 5. Additional Notes & Assumptions
* **Entry Point:** Start the program from `Main.main(String[] args)` inside `src/Main.java`.
* **Currency & Duration Defaults:** All prices are shown in USD (`$`) with two decimal places using `util.Money`. Every lesson defaults to **60 minutes** per session unless a duration add-on changes it.
* **Mutual Exclusion & Format Requirement:** Users must choose one delivery format (*Online* or *At our centre*) before finishing lesson customization, and only **one** format can be active at a time.
* **Payment Simulation:** `CashPayment`, `CardPayment`, and `ApplePayPayment` only simulate payment checks and confirmations in the console without connecting to a real payment service.
* **Project Assets:** The UML Class Diagram (`class_diagram_20615_21139_20002.png`) and Git commit history screenshots (`git_log_20615_1.png`, etc.) are saved in `src/resources/`.
