package stepDefinitions;

public class ucMakinedenCalistirmaFormulu {
    public static void main(String[] args) {
        System.out.println("ucMakinadanCalistirma Adimları");
    }
    // cd %USERPROFILE%\OneDrive\Desktop
    // dir
    // cd test
    // java -jar selenium-server-4.35.0.jar standalone
    // java -jar selenium-server-4.35.0.jar standalone

    // Kesinlikle evet! Harika bir fikir.
    // İşte Selenium Grid'in gerçek gücünü ve "abartılan" o verimliliği tam olarak
    // bu şekilde deneyimleyebilirsiniz.
    // İşte 3 makinenizle bu kurulumu nasıl yapacağınıza dair adım adım bir yol haritası:
    // Makinelerin Rolleri:1.Ana Makineniz (Şu anki makine):
    // Bu makine Hub (Patron) olacak.
    // Ayrıca test kodlarınızı (IntelliJ IDEA'daki Grid_01.java gibi)
    // çalıştırdığınız yer olacak.
    // 2.Diğer İki Makine: Bu makineler Node (İşçi) olacak.
    // Asıl tarayıcılar bu makinelerde açılacak ve testler bu makinelerde koşacak.
    // Adım 1: Hub'ı (Patronu) Ayarlamak (Ana Makinenizde)1.
    // Selenium Server JAR'ı İndirin:
    // Selenium'un resmi sitesinden en son "Selenium Server (Grid)" JAR dosyasını indirin.
    // (Dosya adı selenium-server-4.x.x.jar gibi olacaktır).
    // 2.Hub'ı Başlatın: Komut satırını (CMD veya PowerShell) açın,
    // JAR dosyasını indirdiğiniz dizine gidin ve şu komutu çalıştırın:
    // Shell Scriptjava -jar selenium-server-4.21.0.jar hub
    // (Not: Dosya adını indirdiğiniz versiyonla güncelleyin)
    // Bu komutu çalıştırdığınızda, komut satırı size
    // "Hub is ready" gibi bir mesaj verecek ve dinlemede kalacaktır.
    // Artık patronunuz emirleri bekliyor.
    // Adım 2: Node'ları (İşçileri) Ayarlamak (Diğer İki Makinede)
    // 1.Gereksinimler:•Bu iki makinede Java'nın kurulu olduğundan emin olun.
    // •Testi koşmak istediğiniz tarayıcıların (Chrome, Firefox vb.) kurulu olduğundan emin olun.
    // •İlgili WebDriver'ların (chromedriver.exe, geckodriver.exe) bu makinelerde bulunduğundan
    // ve sistem tarafından erişilebilir bir yerde olduğundan emin olun
    // (PATH'e ekli olması en iyisidir).
    // 2.JAR Dosyasını Kopyalayın: Ana makinenize indirdiğiniz selenium-server-....jar dosyasını bu iki "işçi" makineye de kopyalayın.
    // 3.Node'ları Başlatın: Her iki işçi makinede de komut satırını açın,
    // JAR dosyasını kopyaladığınız dizine gidin ve şu komutu çalıştırın:
    // Shell Scriptjava -jar selenium-server-4.21.0.jar node --hub http://<HUB_MAKINESININ_IP_ADRESI>:4444•
    // En Önemli Kısım: <HUB_MAKINESININ_IP_ADRESI> yazan yere,
    // ana makinenizin (Hub'ın çalıştığı makinenin) yerel IP adresini yazmalısınız.
    // (Örneğin: http://192.168.1.33:4444)Bu komutu her iki işçi makinede de çalıştırdığınızda,
    // ikisi de patronlarına bağlanacak ve görev beklemeye başlayacaklar.
    // Adım 3: Test Kodunu Çalıştırmak (Ana Makinenizde)Grid_01.java dosyanızdaki
    // kod zaten neredeyse hazır.
    // Değiştirmeniz gereken hiçbir şey yok!Java// Bu kod, komutu Hub'a gönderir.
    // Hub, hangi işçi makine müsaitse
    // görevi ona atar.
    //driver = new RemoteWebDriver(new URL("http://192.168.1.33:4444"), new ChromeOptions()); Siz Grid_01.java'yı çalıştırdığınızda, test komutları 192.168.1.33 adresindeki Hub'a gidecek. Hub, "Bir Chrome testi geldi, hangi işçim müsait?" diye bakacak ve görevi boşta olan işçi makinelerden birine devredecektir. Tarayıcının o işçi makinede açıldığını göreceksiniz!Adım 4: Kontrol EtmeHer şeyin yolunda gidip gitmediğini görmek için ana makinenizdeki bir tarayıcıdan şu adrese gidin:http://localhost:4444/grid/consoleBu sayfada, Hub'a bağlı olan iki işçi makinenizi ve üzerinde çalıştırılabilecek tarayıcıları (Chrome, Firefox ikonları vb.) görmelisiniz.Önemli Notlar:•Güvenlik Duvarı (Firewall): Makineler arasındaki iletişimin engellenmemesi için, tüm makinelerde Windows Güvenlik Duvarı'nın Java'ya veya 4444 portuna izin verdiğinden emin olun. En sık karşılaşılan sorun budur.•Ağ: Tüm makinelerin aynı yerel ağda (Wi-Fi veya kablolu) olması gerekir.Bu kurulumu yaptığınızda, makinenizin "ıııhh" demesi duracak, çünkü asıl işi diğer iki makine yapacak. İşte o zaman Selenium Grid'in gerçek gücünü ve keyfini yaşamaya başlarsınız.

    // chrome surumu  . 140.0.7339.128
    // firefox surumu . 142.0.1
    //
  // ana makina komutları
  // java -jar selenium-server-4.35.0.jar hub







}
