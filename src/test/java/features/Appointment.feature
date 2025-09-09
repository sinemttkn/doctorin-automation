Feature: Randevu Yönetimi

  Scenario: Kullanıcı randevu oluşturur, tamamlar ve siler
    Given kullanıcı giriş sayfasında
    When kullanıcı "Test" ve "Test123." bilgileri ile giriş yapar
    And doktor ve departman tanımlar
    And hasta kaydı oluşturur
    And randevu oluşturur
    And randevuyu tamamlar
    Then randevu durumunun "Tamamlandı" olduğunu görür
    And randevuyu siler
    Then randevunun silindiğini doğrular