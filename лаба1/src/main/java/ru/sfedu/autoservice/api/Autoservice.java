package ru.sfedu.autoservice.api;

import ru.sfedu.autoservice.model.Client;
import ru.sfedu.autoservice.model.Master;
import ru.sfedu.autoservice.model.Part;
import ru.sfedu.autoservice.model.StockItem;
import ru.sfedu.autoservice.model.TireStorage;
import ru.sfedu.autoservice.model.Vehicle;
import ru.sfedu.autoservice.model.WorkOrder;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

/**
 * Абстрактный интерфейс автосервиса.
 * Каждый метод соответствует овалу на диаграмме вариантов использования.
 * На вход подаются номера и простые значения, готовые объекты Client или Vehicle снаружи не передаются.
 */
public interface Autoservice {

    /**
     * Вариант «Управлять гаражом». Актор: клиент.
     * Включает {@link #addVehicle}, {@link #updateVehicle}, {@link #deleteVehicle}.
     * Номер клиента приходит сюда. Данные машины клиент вводит отдельно и передаёт в сигнатуру включаемого метода.
     *
     * @param clientId чей гараж
     */
    void manageGarage(long clientId);

    /**
     * Включаемый вариант «Добавить автомобиль».
     * clientId приходит из {@link #manageGarage}. Остальные параметры вводит клиент.
     *
     * @param clientId владелец
     * @param make марка
     * @param model модель
     * @param year год
     * @param vin VIN
     * @param plateNumber госномер
     * @param mileage пробег
     * @param color цвет
     * @return номер нового автомобиля
     */
    Long addVehicle(long clientId, String make, String model, int year, String vin, String plateNumber, int mileage, String color);

    /**
     * Включаемый вариант «Изменить данные автомобиля».
     * Параметры вводит клиент и передаёт в эту сигнатуру.
     *
     * @param vehicleId какой автомобиль
     * @return автомобиль после изменения
     */
    Optional<Vehicle> updateVehicle(long vehicleId, String make, String model, int year, String vin, String plateNumber, int mileage, String color);

    /**
     * Включаемый вариант «Удалить автомобиль».
     *
     * @param vehicleId какой автомобиль убрать из гаража
     */
    void deleteVehicle(long vehicleId);

    /**
     * Вариант «Записаться на обслуживание». Актор: клиент.
     * Включает {@link #chooseVehicle} и {@link #chooseDateAndBay}: их параметры приходят в эту сигнатуру и передаются включаемым методам как есть.
     * Расширение {@link #consultPrice} вызывается, только если askPrice истинно. Описание работ для оценки клиент передаёт в workDescription.
     *
     * @param clientId кто записывается
     * @param vehicleId выбранный автомобиль
     * @param serviceBayId выбранный пост
     * @param scheduledAt выбранные дата и время
     * @param askPrice клиент спрашивает стоимость до записи
     * @param workDescription что нужно сделать, нужно только при askPrice
     * @return номер записи
     */
    Long bookService(long clientId, long vehicleId, long serviceBayId, LocalDateTime scheduledAt, boolean askPrice, String workDescription);

    /**
     * Включаемый вариант «Выбрать автомобиль из гаража».
     * Оба номера приходят из {@link #bookService}.
     *
     * @return выбранный автомобиль, если он принадлежит этому клиенту
     */
    Optional<Vehicle> chooseVehicle(long clientId, long vehicleId);

    /**
     * Включаемый вариант «Выбрать дату и пост».
     * Пост и время приходят из {@link #bookService}.
     *
     * @param serviceBayId пост
     * @param scheduledAt дата и время
     */
    void chooseDateAndBay(long serviceBayId, LocalDateTime scheduledAt);

    /**
     * Расширение «Проконсультироваться о стоимости».
     * Вызывается из {@link #bookService}, когда askPrice истинно.
     * vehicleId и workDescription приходят из сигнатуры родителя.
     *
     * @return ориентировочная стоимость
     */
    BigDecimal consultPrice(long vehicleId, String workDescription);

    /**
     * Вариант «Просмотреть историю». Актор: клиент.
     * Включает {@link #historyWorks}, {@link #historyWhen}, {@link #historyCost}.
     * Номер клиента приходит сюда. Номер заказа для трёх включаемых методов система находит среди заказов этого клиента.
     *
     * @param clientId чья история
     * @return номера его заказов
     */
    List<Long> viewHistory(long clientId);

    /** Включаемый вариант «Что делали». workOrderId система берёт из списка {@link #viewHistory}. */
    String historyWorks(long workOrderId);

    /** Включаемый вариант «Когда делали». workOrderId система берёт из списка {@link #viewHistory}. */
    LocalDateTime historyWhen(long workOrderId);

    /** Включаемый вариант «Во что обошлось». workOrderId система берёт из списка {@link #viewHistory}. */
    BigDecimal historyCost(long workOrderId);

    /**
     * Вариант «Просмотреть заказ-наряд». Актор: клиент.
     * Расширения вызываются по решению клиента и здесь не запускаются сами:
     * согласие — {@link #agreeWork}, отказ — {@link #rejectWork},
     * правки — {@link #requestChanges}, дополнительные работы — {@link #approveExtraWork}.
     * Текст решения клиент передаёт уже в сигнатуру расширения.
     *
     * @param workOrderId какой заказ открыт
     * @return заказ-наряд
     */
    Optional<WorkOrder> viewWorkOrder(long workOrderId);

    /** Расширение «Согласиться». Условие: клиент согласен со сметой. workOrderId — открытый заказ. */
    void agreeWork(long workOrderId);

    /** Расширение «Не согласиться». Условие: клиент отклоняет смету. Причину он вводит сам. */
    void rejectWork(long workOrderId, String reason);

    /** Расширение «Запросить изменения». Условие: клиент просит поправить заказ. Текст он вводит сам. */
    void requestChanges(long workOrderId, String comment);

    /**
     * Расширение «Согласовать дополнительные работы».
     * Условие: в ходе ремонта появились работы сверх сметы. Описание и часы клиент подтверждает сам.
     */
    void approveExtraWork(long workOrderId, String description, BigDecimal hours);

    /**
     * Вариант «Оплатить заказ». Актор: клиент.
     * Включает {@link #payByBank}. Номер счёта система находит по заказу, сумму и способ оплаты клиент передаёт сюда,
     * и они уходят в payByBank без пересчёта.
     *
     * @param workOrderId какой заказ оплачивается
     * @param amount сумма
     * @param paymentMethod CARD, SBP, BANK_TRANSFER или CASH
     * @return номер оплаты
     */
    Long payOrder(long workOrderId, BigDecimal amount, String paymentMethod);

    /**
     * Включаемый вариант «Оплатить банком».
     * invoiceId вычисляет {@link #payOrder}. Сумма и способ приходят из его сигнатуры.
     *
     * @return номер оплаты
     */
    Long payByBank(long invoiceId, BigDecimal amount, String paymentMethod);

    /**
     * Вариант «Скачать документы». Актор: клиент.
     * Включает {@link #downloadWorkAct}, {@link #downloadReceipt}, {@link #downloadWarranty}.
     * Номер заказа приходит сюда и передаётся в акт и гарантию.
     * Номер оплаты для чека система находит по этому заказу.
     *
     * @param workOrderId заказ, чьи документы нужны
     * @return адреса трёх файлов: акт, чек, гарантия
     */
    List<String> downloadDocuments(long workOrderId);

    /** Включаемый вариант «Акт выполненных работ». workOrderId приходит из {@link #downloadDocuments}. @return адрес файла */
    String downloadWorkAct(long workOrderId);

    /** Включаемый вариант «Чек». paymentId система находит по заказу внутри {@link #downloadDocuments}. @return адрес файла */
    String downloadReceipt(long paymentId);

    /** Включаемый вариант «Гарантийный талон». workOrderId приходит из {@link #downloadDocuments}. @return адрес файла */
    String downloadWarranty(long workOrderId);

    /**
     * Вариант «Оставить отзыв». Актор: клиент.
     * Оценку и текст клиент вводит сам.
     *
     * @param workOrderId закрытый заказ
     * @param rating оценка от 1 до 5
     * @param comment текст отзыва
     * @return номер отзыва
     */
    Long leaveReview(long workOrderId, int rating, String comment);

    /**
     * Вариант «Вести базу клиентов». Актор: администратор.
     * Добавление, правка и поиск — методы ниже. ФИО для поиска администратор вводит сам.
     *
     * @param lastName фамилия для поиска, может быть пустой, если нужен весь список
     * @return найденные клиенты
     */
    List<Client> manageClients(String lastName);

    /**
     * Добавить клиента в базу. Вызывается из {@link #manageClients}, данные администратор вводит сам.
     *
     * @return номер клиента
     */
    Long registerClient(String email, String firstName, String lastName, String phone);

    /** Изменить карточку клиента. Номер и новые поля администратор передаёт сам. @return карточка после изменения */
    Optional<Client> updateClient(long clientId, String firstName, String lastName, String phone);

    /**
     * Вариант «Вести расписание». Актор: администратор.
     * Включает {@link #bayLoad} и {@link #masterLoad}.
     * Номер поста или мастера и день администратор передаёт во включаемый метод.
     * {@link #saveScheduleSlot} сохраняет окно поста.
     */
    void manageSchedule();

    /** Включаемый вариант «Загрузка постов». Параметры вводит администратор. @return занятые часы поста в этот день */
    String bayLoad(long serviceBayId, LocalDateTime day);

    /** Включаемый вариант «Загрузка мастеров». Параметры вводит администратор. @return занятые часы мастера в этот день */
    String masterLoad(long masterId, LocalDateTime day);

    /** Окно расписания поста. День недели и часы администратор задаёт сам. @return номер окна */
    Long saveScheduleSlot(long serviceBayId, DayOfWeek dayOfWeek, LocalTime startTime, LocalTime endTime);

    /**
     * Вариант «Принять автомобиль». Актор: администратор.
     * Включает {@link #createWorkOrder}: номера клиента и машины передаются в него из этой сигнатуры.
     * Расширение {@link #registerVehicleOnReceive} вызывается, если vehicleId пустой: машины ещё нет в гараже, марку и VIN администратор вводит здесь.
     * Расширение {@link #receiveUnderWarranty} вызывается, если warranty истинно. Текст гарантии администратор передаёт в warrantyNote.
     *
     * @return номер заказ-наряда
     */
    Long receiveVehicle(long clientId, Long vehicleId, boolean warranty, String warrantyNote,
                        String make, String model, int year, String vin, String plateNumber, int mileage);

    /** Включаемый вариант «Создать заказ-наряд». Номера приходят из {@link #receiveVehicle}. @return номер заказа */
    Long createWorkOrder(long clientId, long vehicleId);

    /** Расширение «Зарегистрировать автомобиль». Условие: у клиента ещё нет этой машины. Поля приходят из {@link #receiveVehicle}. @return номер машины */
    Long registerVehicleOnReceive(long clientId, String make, String model, int year, String vin, String plateNumber, int mileage);

    /** Расширение «Принять по гарантии». Условие: визит гарантийный. Номер заказа и текст приходят из {@link #receiveVehicle}. */
    void receiveUnderWarranty(long workOrderId, String warrantyNote);

    /**
     * Вариант «Редактировать заказ-наряд». Актор: администратор.
     * Что поменять, администратор пишет в comment.
     *
     * @return заказ после правки
     */
    Optional<WorkOrder> editWorkOrder(long workOrderId, String comment);

    /**
     * Вариант «Сформировать смету». Актор: администратор.
     * Включает {@link #calculateCost}. Номер заказа передаётся туда из этой сигнатуры, сумма считается внутри calculateCost.
     *
     * @return номер счёта
     */
    Long buildEstimate(long workOrderId);

    /** Включаемый вариант «Рассчитать стоимость». workOrderId приходит из {@link #buildEstimate}. Сумма — это работы плюс запчасти. @return итоговая стоимость */
    BigDecimal calculateCost(long workOrderId);

    /**
     * Вариант «Назначить мастера». Актор: администратор.
     * Номера заказа, мастера и поста администратор выбирает сам.
     */
    void assignMaster(long workOrderId, long masterId, long serviceBayId, LocalDateTime scheduledAt);

    /**
     * Вариант «Изменить статус заказ-наряда». Актор: администратор.
     * Включает {@link #recordStatusHistory}. Новый статус администратор передаёт сюда, и тот же статус уходит в историю.
     *
     * @param status одно из DRAFT, WAITING_APPROVAL, IN_PROGRESS, WAITING_PARTS, QC, READY, ISSUED, CANCELLED
     */
    void changeWorkOrderStatus(long workOrderId, String status);

    /** Включаемый вариант «Записать в историю изменений». workOrderId и status приходят из {@link #changeWorkOrderStatus}. */
    void recordStatusHistory(long workOrderId, String status);

    /** Вариант «Выдать заказ-наряд». Актор: администратор. Заказ переводится в выданный. */
    void issueWorkOrder(long workOrderId);

    /**
     * Вариант «Выдать автомобиль». Актор: администратор.
     * Включает {@link #issueWarranty}. Номер заказа передаётся в гарантию из этой сигнатуры.
     */
    void issueVehicle(long workOrderId);

    /** Включаемый вариант «Оформить гарантию». workOrderId приходит из {@link #issueVehicle}. @return номер гарантийного талона */
    Long issueWarranty(long workOrderId);

    /**
     * Вариант «Управлять складом запчастей». Актор: администратор.
     * Включает приход, поступление, карточку запчасти, заказ поставщику и минимальный остаток.
     * Количества и артикулы администратор вводит в сигнатуры включаемых методов.
     */
    void manageWarehouse();

    /** Включаемый вариант «Приходовать остатки». @return номер складского движения */
    Long receiveStock(long partId, int quantity, String reason);

    /** Включаемый вариант «Принять поступление». @return номер запчасти */
    Long acceptDelivery(String sku, String name, String brand, int quantity, BigDecimal purchasePrice, BigDecimal salePrice);

    /** Включаемый вариант «Создать запчасть». @return номер запчасти */
    Long createPart(String sku, String name, String brand, BigDecimal purchasePrice, BigDecimal salePrice, int quantity, int minQuantity);

    /** Включаемый вариант «Заказать у поставщика». @return номер заказа поставщику */
    Long orderFromSupplier(long partId, int quantity);

    /** Включаемый вариант «Вести минимальный остаток». @return остатки, которые пора закупать */
    List<StockItem> minimumStock();

    /** Найти запчасть по номеру. @return карточка запчасти */
    Optional<Part> findPart(long partId);

    /**
     * Вариант «Управлять скидками и акциями». Актор: администратор.
     * Включает скидку постоянного клиента, бонусные баллы и акцию.
     * Процент и срок администратор передаёт во включаемый метод.
     */
    void managePromotions();

    /** Включаемый вариант «Скидки постоянным клиентам». */
    void setLoyaltyDiscount(long clientId, int percent);

    /** Включаемый вариант «Бонусная программа». */
    void addLoyaltyPoints(long clientId, int points);

    /** Включаемый вариант «Акции». @return номер акции */
    Long createPromotion(String name, int percent, String validUntil);

    /**
     * Вариант «Управлять шинохранением». Актор: администратор.
     * Включает {@link #acceptTires} и {@link #requestTireTransfer}.
     * Размер, сезон и количество администратор вводит в acceptTires.
     * {@link #releaseTires} возвращает комплект владельцу.
     */
    void manageTireStorage();

    /** Включаемый вариант «Регистрировать приём шин». @return номер хранения */
    Long acceptTires(long vehicleId, String season, String tireSize, int quantity, String storageLocation);

    /** Включаемый вариант «Запросить перенос». Комментарий администратор вводит сам. */
    void requestTireTransfer(long tireStorageId, String comment);

    /** Выдать комплект шин. Дополнение к ведению шинохранения. @return запись хранения */
    Optional<TireStorage> releaseTires(long tireStorageId);

    /**
     * Вариант «Сформировать отчёты». Актор: администратор.
     * Включает выручку, загрузку мастеров, популярные услуги и остатки.
     * Даты периода администратор передаёт в каждый отчёт.
     *
     * @param from начало периода, текст даты
     * @param to конец периода, текст даты
     * @return четыре текста отчётов в том же порядке
     */
    List<String> buildReports(String from, String to);

    /** Включаемый вариант «Выручка». Даты приходят из {@link #buildReports}. */
    BigDecimal revenueReport(String from, String to);

    /** Включаемый вариант «Загрузка мастеров». Даты приходят из {@link #buildReports}. */
    String masterLoadReport(String from, String to);

    /** Включаемый вариант «Популярные услуги». Даты приходят из {@link #buildReports}. */
    String popularServicesReport(String from, String to);

    /** Включаемый вариант «Остатки склада». Период не нужен, считаются текущие остатки. */
    String stockBalanceReport();

    /**
     * Вариант «Провести диагностику». Актор: мастер.
     * Результат мастер вводит сам.
     *
     * @param workOrderId заказ
     * @param result что обнаружено
     * @return текст диагностики
     */
    String runDiagnostics(long workOrderId, String result);

    /**
     * Вариант «Выполнить ремонт». Актор: мастер.
     * Включает {@link #recordLaborTime}, {@link #continueExtraWork}, {@link #requestPart}.
     * Номер заказа приходит сюда. Часы, описание и номер запчасти мастер вводит во включаемые методы.
     */
    void performRepair(long workOrderId);

    /** Включаемый вариант «Отметить время работы». Часы и описание мастер вводит сам. @return номер строки работы */
    Long recordLaborTime(long workOrderId, long masterId, String description, BigDecimal hours);

    /** Включаемый вариант «Продолжить дополнительные работы». Описание мастер вводит сам. */
    void continueExtraWork(long workOrderId, String description);

    /** Включаемый вариант «Запросить запчасть со склада». Номер и количество мастер указывает сам. @return номер строки запчасти */
    Long requestPart(long workOrderId, long partId, int quantity);

    /**
     * Вариант «Провести контроль качества (фото/видео)». Актор: мастер.
     * Адрес файла мастер передаёт сам.
     *
     * @param passed проверка пройдена
     */
    void qualityCheck(long workOrderId, String photoUrl, boolean passed);

    /** Найти мастера по номеру. @return карточка мастера */
    Optional<Master> findMaster(long masterId);
}
