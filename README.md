# Parcel Management System

**Final Project – BSIS 2-A**

**Submitted by:**
- Zhanin May A. Agrete
- Lovelyn E. Pu-od
- Alijah Noah Tamayo

## About the Project

The Parcel Management System is a Java console-based application that helps manage parcel records and delivery schedules. It allows users to add, view, update, remove, and search for parcels. It also organizes parcels based on their delivery deadlines and priority levels using Merge Sort and Counting Sort.

The project has three versions: one where users can enter their own data, one with sample data already included in the program, and one that gets parcel records from an external CSV file.

## Features

- Add new parcel records
- View all parcels
- Sort parcels by delivery deadline using Merge Sort
- Sort parcels by priority using Counting Sort
- View parcels by destination area
- Check overdue parcels
- Update parcel information
- Remove a parcel using its ID
- Search for a parcel using its ID
- Update parcel delivery status

## Sorting Algorithms

The system uses two sorting algorithms to organize the parcel records.

### 1. Merge Sort – Delivery Deadline

Merge Sort arranges parcels based on their delivery deadlines, starting from the earliest to the latest. If two parcels have the same deadline, their parcel IDs are used to determine their order.

| Case | Time Complexity |
|---|---|
| Best | O(n log n) |
| Average | O(n log n) |
| Worst | O(n log n) |

**Space Complexity:** O(n)

### 2. Counting Sort – Parcel Priority

Counting Sort arranges parcels based on their priority levels, from highest to lowest.

The priority order is:

1. EXPRESS
2. HIGH
3. STANDARD
4. ECONOMY

It is a stable sorting algorithm, which means parcels with the same priority keep their original relative order.

| Case | Time Complexity |
|---|---|
| Best | O(n + k) |
| Average | O(n + k) |
| Worst | O(n + k) |

**Space Complexity:** O(n + k)

Where:
- `n` – Number of parcels
- `k` – Number of priority levels (4)

## Parcel Information

Each parcel record includes:

| Field | Description |
|---|---|
| Parcel ID | Unique ID assigned to the parcel |
| Recipient | Name of the recipient |
| Destination Area | Parcel's delivery location |
| Delivery Deadline | Date and time when the parcel should be delivered |
| Priority Level | Priority assigned to the parcel |
| Delivery Status | Current status of the parcel |

### Delivery Status

- `PENDING` – Waiting for delivery
- `IN_TRANSIT` – Currently being delivered
- `DELIVERED` – Successfully delivered

## System Versions

The project has three versions:

### 1. Custom Input / No-Data Version

This version starts with an empty parcel list. Users can enter their own parcel information through the program.

### 2. Hardcoded Dataset Version

This version already has 100 sample parcel records generated in the Java program.

### 3. External CSV Dataset Version

This version reads 100 sample parcel records from an external file named `sample_parcels.csv`.

The CSV file contains these columns:

```csv
ParcelID,Recipient,DestinationArea,Deadline,Priority,Status
```

The deadline must follow this format: `yyyy-MM-dd HH:mm`.

For this version to work, the CSV file must be placed in the correct project folder.

## How to Run the Program

### Requirements

- Java Development Kit (JDK)
- Java-compatible IDE or terminal
- `sample_parcels.csv` for the external CSV version

### Step 1: Open the Project Folder

Open the folder of the version you want to run in your terminal or command prompt.

### Step 2: Compile the Java Files

```bash
javac *.java
```

### Step 3: Run the Program

```bash
java Main
```

## Main Menu

The program has the following menu options:

```text
===============================================
          PARCEL MANAGEMENT SYSTEM
===============================================

1.  Add New Parcel
2.  View All Parcels
3.  Sort by Delivery Deadline (Merge Sort)
4.  Sort by Priority (Counting Sort)
5.  View Delivery Schedule by Area
6.  View Overdue Parcels
7.  Update Parcel Information
8.  Remove Parcel
9.  Search Parcel by ID
10. Update Delivery Status
0.  Exit
```

## Project Files

| File | Purpose |
|---|---|
| `Main.java` | Runs the program and displays the main menu |
| `Parcel.java` | Contains the parcel information |
| `ParcelScheduler.java` | Handles parcel records and scheduling |
| `MergeSort.java` | Sorts parcels by delivery deadline |
| `CountingSort.java` | Sorts parcels by priority |
| `Priority.java` | Contains the parcel priority levels |
| `DeliveryStatus.java` | Contains the delivery status options |
| `sample_parcels.csv` | Stores the sample parcel records for the CSV version |

## Limitations

- The program runs through a console interface.
- Parcel records are stored in memory while the program is running.
- Changes are not automatically saved after closing the program.
- The CSV version can read records from the file, but changes made in the program are not saved back to the CSV.
- The priority levels are already set and cannot be customized.
- Delivery status must be updated manually.
- The system does not have GPS tracking or automatic route planning.

## Project Objective

This project aims to make parcel records and delivery schedules easier to manage. It also shows how Merge Sort and Counting Sort can be used in a real-world situation, particularly in arranging delivery deadlines and organizing parcels according to their priority.

**Final Project – BSIS 2-A**
