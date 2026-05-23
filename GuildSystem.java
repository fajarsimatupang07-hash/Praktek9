import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GuildSystem {
    public static void main(String[] args) {
        
        // ====================================================================
        // 2. IMPLEMENTASI SET (Pencegah KTP Dobel)
        // ====================================================================
        Set<String> registeredID = new HashSet<>();
        
        // Memasukkan 3 ID (Sengaja dibuat dobel pada "A01")
        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // Akan otomatis ditolak oleh HashSet karena sudah ada

        // ====================================================================
        // 3. IMPLEMENTASI LIST (History Log)
        // ====================================================================
        List<String> loginHistory = new ArrayList<>();
        
        // Memasukkan data riwayat login log pemain
        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        // ====================================================================
        // 4. IMPLEMENTASI MAP (Database Cepat)
        // ====================================================================
        Map<String, String> memberJob = new HashMap<>();
        
        // Memasukkan data dengan Key (ID) dan Value (Pekerjaan/Job)
        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        // ====================================================================
        // 5. OUTPUT (Print ke Terminal)
        // ====================================================================
        
        // a. Print ukuran dari registeredID menggunakan .size()
        System.out.println("=== 1. VERIFIKASI SET (ANTI-DUPLIKAT) ===");
        System.out.println("Ukuran registeredID: " + registeredID.size()); 
        System.out.println("Isi ID di Set      : " + registeredID);
        System.out.println();

        // b. Lakukan perulangan (foreach) pada loginHistory dan print isinya
        System.out.println("=== 2. HISTORY LOG (LIST) ===");
        for (String log : loginHistory) {
            System.out.println(log);
        }
        System.out.println();

        // c. Ambil data Job dari ID "A02" secara langsung menggunakan .get()
        System.out.println("=== 3. PENCARIAN CEPAT DATABASE (MAP) ===");
        
        // SYARAT MUTLAK: Mengambil data Job secara instan dengan kompleksitas O(1) tanpa looping
        String jobA02 = memberJob.get("A02");
        
        System.out.println("Job dari ID A02: " + jobA02);
    }
}