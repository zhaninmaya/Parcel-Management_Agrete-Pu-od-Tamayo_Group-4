PARCEL MANAGEMENT SYSTEM

This version reads its sample parcel records from a separate CSV file named sample_parcels.csv. The dataset contains 100 sample parcel records. You can edit the CSV file using Excel or a text editor.

FILES
- Main.java and the other Java files: program source code
- sample_parcels.csv: external sample parcel dataset

DATASET FORMAT
The CSV file uses these columns in this exact order:
ParcelID,Recipient,DestinationArea,Deadline,Priority,Status

Deadline format: yyyy-MM-dd HH:mm
Priority values: EXPRESS, HIGH, STANDARD, ECONOMY
Status values: PENDING, IN_TRANSIT, DELIVERED


HOW TO RUN IN jGRASP
1. Extract the ZIP file.
2. Open the parcel-system folder.
3. Open Main.java in jGRASP.
4. Make sure all .java files are in the same folder.
5. Set the working directory to the parcel-system folder (Settings / Compiler Settings or the working-directory option, depending on your jGRASP version).
6. Compile Main.java, then run it.


FEATURES
- Load sample parcels from an external CSV dataset
- Add, view, update, remove, and search parcels
- Sort by delivery deadline using Merge Sort
- Sort by priority using Counting Sort
- View delivery schedule grouped by destination area
- View overdue parcels
- Update delivery status

