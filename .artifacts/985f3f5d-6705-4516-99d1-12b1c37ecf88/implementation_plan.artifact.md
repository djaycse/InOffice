# Implementation Plan - Configurable Geofence Radius

Allow the geofence radius (currently fixed at 50m) to be configurable via the settings area.

## Proposed Changes

### [Data Layer]

#### [MODIFY] [WorkDataStore.kt](file:///C:/Users/kcbkm/AndroidStudioProjects/InOffice/app/src/main/java/net/qs/inoffice/data/WorkDataStore.kt)
- Add `KEY_GEOFENCE_RADIUS` constant.
- Add `geofenceRadius: Flow<Int>` property with a default value of 50.
- Add `saveGeofenceRadius(radius: Int)` function.

### [Logic Layer]

#### [MODIFY] [LocationWorker.kt](file:///C:/Users/kcbkm/AndroidStudioProjects/InOffice/app/src/main/java/net/qs/inoffice/worker/LocationWorker.kt)
- Retrieve the geofence radius from `WorkDataStore`.
- Use the configured radius instead of the hardcoded 50m in the distance check.

### [UI Layer]

#### [MODIFY] [WifiSettingsScreen.kt](file:///C:/Users/kcbkm/AndroidStudioProjects/InOffice/app/src/main/java/net/qs/inoffice/WifiSettingsScreen.kt)
- Add a new `OutlinedTextField` to allow users to configure the "Geofence radius (meters)".
- Ensure the value is saved to `WorkDataStore` when clicking "Save".

#### [MODIFY] [OfficeLocationsScreen.kt](file:///C:/Users/kcbkm/AndroidStudioProjects/InOffice/app/src/main/java/net/qs/inoffice/OfficeLocationsScreen.kt)
- Update the description text to dynamically display the configured geofence radius instead of the hardcoded "50 meters".

## Verification Plan

### Automated Tests
- No automated tests available for this specific logic in the current project, but manual verification will be performed.

### Manual Verification
1. Open the app and navigate to **Settings > Auto-detect**.
2. Change the "Geofence radius" to a new value (e.g., 100m).
3. Save the settings.
4. Navigate to **Office Locations** and verify the description text now mentions the new radius (e.g., "within 100 meters").
5. Verify that `LocationWorker` uses the new radius during location checks (can be verified by checking logs if available or by simulation).
