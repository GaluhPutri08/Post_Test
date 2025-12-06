
public class ScoreAnalyzerTest {

    public String classifyResult(int[] scores) {
        if (scores == null || scores.length == 0) {
            return "Poor";
        }

        int sum = 0;
        int count = scores.length;

        for (int s : scores) {
            if (s >= 0 && s <= 100) {
                sum += s;
            }
            // nilai invalid tetap dihitung jumlah datanya (sesuai test)
        }

        double avg = (double) sum / count;

        if (avg >= 85) return "Excellent";
        else if (avg >= 70) return "Good";
        else if (avg >= 60) return "Fair";
        else return "Poor";
    }
}
