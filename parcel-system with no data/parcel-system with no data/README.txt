PARCEL MANAGEMENT SYSTEM - CUSTOM INPUT VERSION

This version starts with an empty parcel list. You can enter your own parcel records when prompted at startup,
or choose N and add parcels later using option 1 in the main menu.

For each parcel, enter:
- Parcel ID (must be unique)
- Recipient name
- Destination area
- Delivery deadline in yyyy-MM-dd HH:mm format
- Priority: EXPRESS, HIGH, STANDARD, or ECONOMY (choose from the numbered menu)
- Delivery status: PENDING, IN_TRANSIT, or DELIVERED

FEATURES
- Add, view, update, remove, and search parcels
- Sort by delivery deadline using Merge Sort
- Sort by priority using Counting Sort
- View delivery schedule grouped by destination area
- View overdue parcels
- Update delivery status

HOW TO RUN
1. Extract this ZIP file.
2. Open a terminal or command prompt in the parcel-system folder.
3. Compile: javac *.java
4. Run: java Main

