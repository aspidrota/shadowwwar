package com.mortisona.shadowwar.quest;

import com.mortisona.shadowwar.item.ShadowWarItems;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Formatting;

public final class ShadowWarQuests {
    private static final String STAGE_PREFIX = "shadowwar_stage_";

    private ShadowWarQuests() {}

    public static void registerCallbacks() {
        // Interactions are routed directly from the NPC and custom quest blocks.
    }

    public static void talkToTemiz(PlayerEntity player) {
        switch (getStage(player)) {
            case 0 -> {
                giveIfMissing(player, ShadowWarItems.RECRUIT_BADGE);
                setStage(player, 1);
                DialogueUI.say(player, "Темиз Харриер", "Новый рекрут. Жетон оставь при себе. Сначала забери личное дело в архиве на нижнем уровне. И не пытайся искать там что-нибудь ещё.", Formatting.DARK_RED);
                objective(player, "01 / ЛИЧНОЕ ДЕЛО", "Найди архивный терминал на втором подземном уровне.");
            }
            case 1 -> {
                giveIfMissing(player, ShadowWarItems.RECRUIT_BADGE);
                DialogueUI.say(player, "Темиз Харриер", "Архив находится под главным корпусом. Терминал отмечен на стене. Получи дело и возвращайся сюда.", Formatting.DARK_RED);
                objective(player, "01 / ЛИЧНОЕ ДЕЛО", "Активируй архивный терминал.");
            }
            case 2 -> {
                if (!has(player, ShadowWarItems.PERSONNEL_DOSSIER)) {
                    giveIfMissing(player, ShadowWarItems.PERSONNEL_DOSSIER);
                    DialogueUI.notice(player, "Система архива", "Копия личного дела восстановлена. Передай её Темизу.");
                }
                take(player, ShadowWarItems.PERSONNEL_DOSSIER);
                giveIfMissing(player, ShadowWarItems.SIGNAL_KEY);
                setStage(player, 3);
                DialogueUI.say(player, "Темиз Харриер", "Дело получено. Теперь проверь сигнальную консоль на башне. Нужна запись с самой консоли, а не твоя интерпретация увиденного.", Formatting.DARK_RED);
                objective(player, "02 / СИГНАЛЬНАЯ БАШНЯ", "Поднимись на башню и активируй консоль ключом Темиза.");
            }
            case 3 -> {
                giveIfMissing(player, ShadowWarItems.SIGNAL_KEY);
                DialogueUI.say(player, "Темиз Харриер", "Консоль наверху сигнальной башни. Ключ у тебя. Не перепутай её с декоративной штуковиной у входа.", Formatting.DARK_RED);
                objective(player, "02 / СИГНАЛЬНАЯ БАШНЯ", "Активируй сигнальную консоль.");
            }
            case 4 -> {
                if (!has(player, ShadowWarItems.SIGNAL_REPORT)) {
                    giveIfMissing(player, ShadowWarItems.SIGNAL_REPORT);
                    DialogueUI.notice(player, "Система связи", "Запись сигнала восстановлена из буфера консоли.");
                }
                take(player, ShadowWarItems.SIGNAL_REPORT);
                giveIfMissing(player, ShadowWarItems.SUPPLY_ORDER);
                setStage(player, 5);
                DialogueUI.say(player, "Темиз Харриер", "Сигнал чистый. Теперь проверим, умеешь ли ты выполнять простые распоряжения без сопровождения. Забери полевой комплект в казарменном крыле.", Formatting.DARK_RED);
                objective(player, "03 / СНАРЯЖЕНИЕ", "Найди склад снабжения в казармах и получи полевой комплект.");
            }
            case 5 -> {
                giveIfMissing(player, ShadowWarItems.SUPPLY_ORDER);
                DialogueUI.say(player, "Темиз Харриер", "Склад в восточном крыле. Предъяви приказ на выдачу. Я бы посоветовал не разбирать комплект прямо посреди коридора.", Formatting.DARK_RED);
                objective(player, "03 / СНАРЯЖЕНИЕ", "Активируй складской пункт в казармах.");
            }
            case 6 -> {
                if (!has(player, ShadowWarItems.FIELD_KIT)) {
                    giveIfMissing(player, ShadowWarItems.FIELD_KIT);
                    DialogueUI.notice(player, "Система снабжения", "Полевой комплект повторно выдан по записи в журнале.");
                }
                DialogueUI.say(player, "Темиз Харриер", "Комплект у тебя. Осталась проверка на учебном посту во внутреннем дворе. Это не экзамен, так что постарайся не превратить его в представление.", Formatting.DARK_RED);
                objective(player, "04 / ПРОВЕРКА", "Используй учебный пост во внутреннем дворе.");
            }
            case 7 -> {
                if (!has(player, ShadowWarItems.TRAINING_REPORT)) {
                    giveIfMissing(player, ShadowWarItems.TRAINING_REPORT);
                    DialogueUI.notice(player, "Учебный журнал", "Результат проверки восстановлен из записи инструктора.");
                }
                take(player, ShadowWarItems.TRAINING_REPORT);
                giveIfMissing(player, ShadowWarItems.COMMENDATION);
                setStage(player, 8);
                DialogueUI.say(player, "Темиз Харриер", "Проверка пройдена. Тебе оформлен первый допуск. Не путай это с доверием, оно за один день не выдаётся.", Formatting.DARK_RED);
                objective(player, "ПРОЛОГ ЗАВЕРШЁН", "Ты принят в Теневую армию. Обратись к Темизу за дальнейшими распоряжениями.");
            }
            default -> {
                giveIfMissing(player, ShadowWarItems.COMMENDATION);
                DialogueUI.say(player, "Темиз Харриер", "Твой первый допуск оформлен. Дальше будет больше работы и меньше объяснений. Привыкай задавать вопросы до того, как что-нибудь сломаешь.", Formatting.DARK_RED);
                objective(player, "ДОПУСК ПОДТВЕРЖДЁН", "Пролог завершён. Новые задания появятся в следующих главах.");
            }
        }
    }

    public static void useArchive(PlayerEntity player) {
        int stage = getStage(player);
        if (stage == 0) {
            DialogueUI.say(player, "Архивный терминал", "Доступ закрыт. Сначала получи жетон рекрута у Темиза.", Formatting.DARK_AQUA);
            return;
        }
        if (stage > 1) {
            DialogueUI.say(player, "Архивный терминал", "Запись уже внесена в твоё личное дело. Повторный запрос не требуется.", Formatting.DARK_AQUA);
            return;
        }
        if (!has(player, ShadowWarItems.RECRUIT_BADGE)) {
            giveIfMissing(player, ShadowWarItems.RECRUIT_BADGE);
            DialogueUI.notice(player, "Архивный терминал", "Жетон рекрута восстановлен. Повтори запрос.");
            return;
        }
        giveIfMissing(player, ShadowWarItems.PERSONNEL_DOSSIER);
        setStage(player, 2);
        DialogueUI.say(player, "Архивный терминал", "Личное дело найдено и скопировано. На экране появилась отметка: «Передать регнатору».", Formatting.DARK_AQUA);
        objective(player, "01 / ЛИЧНОЕ ДЕЛО", "Вернись к Темизу и передай ему дело.");
    }

    public static void useSignalConsole(PlayerEntity player) {
        int stage = getStage(player);
        if (stage < 3) {
            DialogueUI.say(player, "Сигнальная консоль", "Система заблокирована. Для доступа требуется ключ, выданный регнатором.", Formatting.DARK_AQUA);
            return;
        }
        if (stage > 3) {
            DialogueUI.say(player, "Сигнальная консоль", "Последний сигнал уже подтверждён и сохранён в журнале.", Formatting.DARK_AQUA);
            return;
        }
        if (!has(player, ShadowWarItems.SIGNAL_KEY)) {
            giveIfMissing(player, ShadowWarItems.SIGNAL_KEY);
            DialogueUI.notice(player, "Сигнальная консоль", "Ключ отсутствует. Повторная выдача запрошена у Темиза.");
            return;
        }
        take(player, ShadowWarItems.SIGNAL_KEY);
        giveIfMissing(player, ShadowWarItems.SIGNAL_REPORT);
        setStage(player, 4);
        DialogueUI.say(player, "Сигнальная консоль", "Связь проверена. Служебная запись сформирована. Возвращайся к регнатору.", Formatting.DARK_AQUA);
        objective(player, "02 / СИГНАЛЬНАЯ БАШНЯ", "Передай Темизу запись сигнала.");
    }

    public static void useSupplyCache(PlayerEntity player) {
        int stage = getStage(player);
        if (stage < 5) {
            DialogueUI.say(player, "Склад снабжения", "Выдача приостановлена. В журнале нет распоряжения на комплект.", Formatting.DARK_AQUA);
            return;
        }
        if (stage > 5) {
            DialogueUI.say(player, "Склад снабжения", "Твой полевой комплект уже выдан. Повторная выдача не предусмотрена.", Formatting.DARK_AQUA);
            return;
        }
        if (!has(player, ShadowWarItems.SUPPLY_ORDER)) {
            giveIfMissing(player, ShadowWarItems.SUPPLY_ORDER);
            DialogueUI.notice(player, "Склад снабжения", "Приказ восстановлен из журнала. Повтори выдачу.");
            return;
        }
        take(player, ShadowWarItems.SUPPLY_ORDER);
        giveIfMissing(player, ShadowWarItems.FIELD_KIT);
        setStage(player, 6);
        DialogueUI.say(player, "Склад снабжения", "Полевой комплект выдан. Комплектность отмечена в журнале. Следующая отметка: учебный пост.", Formatting.DARK_AQUA);
        objective(player, "04 / ПРОВЕРКА", "Используй учебный пост во внутреннем дворе.");
    }

    public static void useTrainingPost(PlayerEntity player) {
        int stage = getStage(player);
        if (stage < 6) {
            DialogueUI.say(player, "Учебный пост", "Проверка недоступна. Сначала получи полевой комплект в казармах.", Formatting.DARK_AQUA);
            return;
        }
        if (stage > 6) {
            DialogueUI.say(player, "Учебный пост", "Твоя проверка уже внесена в журнал. Повторять её не требуется.", Formatting.DARK_AQUA);
            return;
        }
        if (!has(player, ShadowWarItems.FIELD_KIT)) {
            giveIfMissing(player, ShadowWarItems.FIELD_KIT);
            DialogueUI.notice(player, "Учебный пост", "Комплект восстановлен по учётной записи. Повтори проверку.");
            return;
        }
        take(player, ShadowWarItems.FIELD_KIT);
        giveIfMissing(player, ShadowWarItems.TRAINING_REPORT);
        setStage(player, 7);
        DialogueUI.say(player, "Учебный пост", "Проверка завершена. Отметка инструктора сохранена. Отнеси отчёт Темизу.", Formatting.DARK_AQUA);
        objective(player, "05 / ДОКЛАД", "Вернись к Темизу с отчётом учебной проверки.");
    }

    public static void showOperationsBriefing(PlayerEntity player) {
        DialogueUI.say(player, "Оперативная доска", "БЕЛЫЙ ТРОН. Внутренний штаб Теневой армии. Доступ к сведениям ограничен.\n\nПРАВИЛО КАНАЛА: «волк вернулся» / «стая ждала» / «дождались».\n\nПОМЕТКА: приказы регнатора имеют приоритет над распоряжениями внешних ведомств. Не обсуждать состав подразделения за пределами базы.", Formatting.DARK_PURPLE);
    }

    public static void showStatus(PlayerEntity player) {
        switch (getStage(player)) {
            case 0 -> objective(player, "ПРОЛОГ / НАЧАЛО", "Найди Темиза в главном корпусе Белого Трона.");
            case 1 -> objective(player, "01 / ЛИЧНОЕ ДЕЛО", "Найди архивный терминал на втором подземном уровне.");
            case 2 -> objective(player, "01 / ЛИЧНОЕ ДЕЛО", "Вернись к Темизу с личным делом.");
            case 3 -> objective(player, "02 / СИГНАЛЬНАЯ БАШНЯ", "Активируй консоль ключом Темиза.");
            case 4 -> objective(player, "02 / СИГНАЛЬНАЯ БАШНЯ", "Вернись к Темизу с записью сигнала.");
            case 5 -> objective(player, "03 / СНАРЯЖЕНИЕ", "Получи полевой комплект на складе в казармах.");
            case 6 -> objective(player, "04 / ПРОВЕРКА", "Используй учебный пост во внутреннем дворе.");
            case 7 -> objective(player, "05 / ДОКЛАД", "Передай Темизу отчёт учебной проверки.");
            default -> objective(player, "ПРОЛОГ ЗАВЕРШЁН", "Ты принят в Теневую армию. Новые задания появятся в следующих главах.");
        }
    }

    public static void reset(PlayerEntity player) {
        for (int stage = 1; stage <= 8; stage++) player.removeCommandTag(STAGE_PREFIX + stage);
        removeAll(player, ShadowWarItems.RECRUIT_BADGE);
        removeAll(player, ShadowWarItems.PERSONNEL_DOSSIER);
        removeAll(player, ShadowWarItems.SIGNAL_KEY);
        removeAll(player, ShadowWarItems.SIGNAL_REPORT);
        removeAll(player, ShadowWarItems.SUPPLY_ORDER);
        removeAll(player, ShadowWarItems.FIELD_KIT);
        removeAll(player, ShadowWarItems.TRAINING_REPORT);
        removeAll(player, ShadowWarItems.COMMENDATION);
        DialogueUI.notice(player, "Система рекрутинга", "Прогресс пролога сброшен. Поговори с Темизом, чтобы начать заново.");
    }

    private static void objective(PlayerEntity player, String title, String detail) {
        DialogueUI.objective(player, title, detail);
    }

    private static int getStage(PlayerEntity player) {
        for (int stage = 1; stage <= 8; stage++) {
            if (player.getCommandTags().contains(STAGE_PREFIX + stage)) return stage;
        }
        return 0;
    }

    private static void setStage(PlayerEntity player, int newStage) {
        for (int stage = 1; stage <= 8; stage++) player.removeCommandTag(STAGE_PREFIX + stage);
        player.addCommandTag(STAGE_PREFIX + newStage);
    }

    private static boolean has(PlayerEntity player, Item item) {
        for (int i = 0; i < player.getInventory().size(); i++) {
            if (player.getInventory().getStack(i).isOf(item)) return true;
        }
        return false;
    }

    private static void giveIfMissing(PlayerEntity player, Item item) {
        if (has(player, item)) return;
        ItemStack stack = new ItemStack(item);
        if (!player.getInventory().insertStack(stack)) player.dropItem(stack, false);
    }

    private static boolean take(PlayerEntity player, Item item) {
        for (int i = 0; i < player.getInventory().size(); i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if (stack.isOf(item)) {
                stack.decrement(1);
                return true;
            }
        }
        return false;
    }

    private static void removeAll(PlayerEntity player, Item item) {
        for (int i = 0; i < player.getInventory().size(); i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if (stack.isOf(item)) player.getInventory().setStack(i, ItemStack.EMPTY);
        }
    }
}
