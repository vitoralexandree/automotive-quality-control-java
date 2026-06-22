public class ExactQuality {

    public static void main(String[] args) {
        boolean isBatchInQuarantine = false;
        boolean hasDefect = true;
        boolean isDefectCritical = false;
        boolean clientAllowsRework = true;

        if (isBatchInQuarantine){
            System.out.println("CRITICAL: Batch in Quarantine.  Status: SCRAP");
            return;
        }
        if (!hasDefect) {
            System.out.println("🟢 OK: Part approved for shipment.");
            return;
        }
        if (isDefectCritical || !clientAllowsRework) {
            System.out.println("🔴 SCRAP: Defect is critical or rework not allowed.");
            return;
        }
        System.out.println("🟡 REWORK: Send to polishing bench.");
    }

}
