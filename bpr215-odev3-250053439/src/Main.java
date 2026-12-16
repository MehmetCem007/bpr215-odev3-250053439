import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        // 1. Başlık Satırı (Kendi adınızı ve öğrenci numaranızı giriniz)
        System.out.println("BPR215 Ödev 3 | Mehmet Cem Erkan | 250053439");
        System.out.println("==========================================================");

        Contact[] initialContacts = {
                new Contact("Hande Yurt", "5376397250", "Alanya"),
                new Contact("Derya Polat", "5334234785", "Antalya"),
                new Contact("Murat Er", "5366496171", "Alanya"),
                new Contact("Berk Aslan", "5463383683", "Konya"),
                new Contact("Fatma Gezer", "5550951092", "Manavgat"),
                new Contact("Kerem Bal", "5312597620", "Alanya"),
                new Contact("Okan Tekin", "5403804733", "Antalya"),
                new Contact("Ahmet Kaya", "5458085012", "Alanya"),
                new Contact("Cansu Er", "5500282669", "İzmir"),
                new Contact("Emre Tan", "5559778857", "Alanya"),
                new Contact("Gökhan Uslu", "5496843463", "Konya"),
                new Contact("Irmak Sezer", "5379343270", "Antalya"),
                new Contact("Leyla Kurt", "5342604684", "Alanya"),
                new Contact("Nazlı Koç", "5302996023", "Manavgat"),
                new Contact("Pelin Ateş", "5387180606", "Alanya")
        };


        System.out.println("\n--- 2. İKİLİ ARAMA AĞACI (15 KİŞİ) ---");
        ContactTree contactTree = new ContactTree();
        for (Contact contact : initialContacts) {
            contactTree.insert(contact);
        }

        System.out.println("Kişi Sayısı (size): " + contactTree.size());
        System.out.println("Yükseklik (height): " + contactTree.height());

        System.out.println("\nInOrder (Alfabetik Sıra):");
        contactTree.printInOrder();

        System.out.println("PreOrder:");
        contactTree.printPreOrder();


        System.out.println("--- 3. ARAMA, ÖNEK VE TEKRARLI EKLEME ---");
        Contact found = contactTree.find("Pelin Ateş");
        System.out.println("Bulunan: " + found);

        Contact notFound = contactTree.find("Zeynep Ak");
        System.out.println("Bulunan: " + notFound);

        System.out.println("\nÖnek 'K' ile başlayanlar:");
        contactTree.printByPrefix("K");

        System.out.println("\nÖnek 'Le' ile başlayanlar:");
        contactTree.printByPrefix("Le");

        boolean duplicateInserted = contactTree.insert(new Contact("Hande Yurt", "5390001122", "İzmir"));
        System.out.println("\nAynı isimle (Hande Yurt) ikinci ekleme sonucu: " + duplicateInserted);


        System.out.println("\n--- 4. SİLME İŞLEMLERİ ---");
        System.out.println("1) Ahmet Kaya (yaprak) siliniyor: " + contactTree.delete("Ahmet Kaya"));
        System.out.println("Yükseklik: " + contactTree.height());
        System.out.println("PreOrder:");
        contactTree.printPreOrder();

        System.out.println("2) Berk Aslan (tek çocuklu) siliniyor: " + contactTree.delete("Berk Aslan"));
        System.out.println("Yükseklik: " + contactTree.height());
        System.out.println("PreOrder:");
        contactTree.printPreOrder();

        System.out.println("3) Hande Yurt (kök, iki çocuklu) siliniyor: " + contactTree.delete("Hande Yurt"));
        System.out.println("Yükseklik: " + contactTree.height());
        System.out.println("PreOrder:");
        contactTree.printPreOrder();


        System.out.println("--- 5. DENGESİZ AĞAÇ DENEYİ (ALFABETİK EKLEME) ---");
        String[] sortedNames = {
                "Ahmet Kaya", "Berk Aslan", "Cansu Er", "Derya Polat", "Emre Tan",
                "Fatma Gezer", "Gökhan Uslu", "Hande Yurt", "Irmak Sezer", "Kerem Bal",
                "Leyla Kurt", "Murat Er", "Nazlı Koç", "Okan Tekin", "Pelin Ateş"
        };
        ContactTree unbalancedTree = new ContactTree();
        for (String name : sortedNames) {
            for (Contact contact : initialContacts) {
                if (contact.getName().equals(name)) {
                    unbalancedTree.insert(contact);
                    break;
                }
            }
        }
        System.out.println("Dengesiz ağaç yüksekliği: " + unbalancedTree.height());
        Contact pelinUnbalanced = unbalancedTree.find("Pelin Ateş");
        System.out.println("Bulunan: " + pelinUnbalanced);

        // 6. Hash Tablosu (PhoneIndex)
        System.out.println("\n--- 6. HASH TABLOSU (PHONE INDEX) ---");
        PhoneIndex phoneIndex = new PhoneIndex();
        for (Contact contact : initialContacts) {
            phoneIndex.put(contact.getPhone(), contact);
        }
        System.out.println("Toplam kayıt: " + phoneIndex.size() + " | Son kapasite: " + phoneIndex.capacity());
        System.out.println("\nKova Dağılımı:");
        phoneIndex.printBuckets();

        System.out.println("\nArama (5376397250): " + phoneIndex.get("5376397250"));
        System.out.println("Arama (5999999999): " + phoneIndex.get("5999999999"));
        System.out.println("Silme (5376397250): " + phoneIndex.remove("5376397250"));
        System.out.println("Silme sonrası arama (5376397250): " + phoneIndex.get("5376397250"));


        String samplePhone = "5376397250";
        System.out.println("\n[Soru 4] Telefon '" + samplePhone + "' hashCode(): " + samplePhone.hashCode()
                + " | Kapasite 8 için kova: " + Math.floorMod(samplePhone.hashCode(), 8));


        System.out.println("\n--- 7. JAVA COLLECTIONS (HASHSET & HASHMAP) ---");
        Set<Contact> importedSet = new HashSet<>();
        importedSet.add(new Contact("Selin Ak", "5459990001", "Alanya"));
        importedSet.add(new Contact("Tolga Yaman", "5459990002", "Konya"));
        importedSet.add(new Contact("Selin Ak", "5459990001", "Alanya"));
        importedSet.add(new Contact("Umut Ece", "5459990003", "Antalya"));
        importedSet.add(new Contact("Veli Oral", "5459990004", "İzmir"));
        importedSet.add(new Contact("Tolga Yaman", "5459990002", "Konya"));
        System.out.println("HashSet boyutu (6 ekleme sonrası): " + importedSet.size());

        Map<String, Integer> cityCounts = new HashMap<>();
        for (Contact contact : initialContacts) {
            cityCounts.put(contact.getCity(), cityCounts.getOrDefault(contact.getCity(), 0) + 1);
        }
        System.out.println("Şehirlere göre kişi sayısı (HashMap): " + cityCounts);
    }
}
