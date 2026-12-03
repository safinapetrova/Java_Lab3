package ru.petrova.model;

import java.util.Map;
import java.util.TreeMap;

public class PhoneBook {
    private final Map<String, String> nameToPhone = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    public PhoneBook() {
    }

    public String add(String phone, String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Телефон не может быть пустым");
        }
        if (!phone.trim().matches("[0-9+\\-() ]+")) {
            throw new IllegalArgumentException(
                    "Телефон должен содержать только цифры, знаки +, -, скобки и пробелы");
        }
        name = name.trim();
        phone = phone.trim();

        // Проверка: один телефон не может принадлежать разным именам
        if (nameToPhone.containsValue(phone) && !phone.equals(nameToPhone.get(name))) {
            String existingName = findNameByPhone(phone);
            throw new IllegalArgumentException(
                    "Телефон " + phone + " уже принадлежит контакту " + existingName);
        }

        return nameToPhone.put(name, phone);
    }

    private String findNameByPhone(String phone) {
        for (Map.Entry<String, String> entry : nameToPhone.entrySet()) {
            if (entry.getValue().equals(phone)) {
                return entry.getKey();
            }
        }
        return null;
    }

    public boolean remove(String name) {
        return nameToPhone.remove(name.trim()) != null;
    }

    public String get(String name) {
        return nameToPhone.get(name.trim());
    }

    public boolean containsName(String name) {
        return nameToPhone.containsKey(name.trim());
    }

    public boolean containsPhone(String phone) {
        return nameToPhone.containsValue(phone.trim());
    }

    public int size() {
        return nameToPhone.size();
    }

    public String[] getAllPairs() {
        return nameToPhone.entrySet().stream()
                .map(e -> e.getValue() + " - " + e.getKey())
                .toArray(String[]::new);
    }

    public String[] getAllPhones() {
        return nameToPhone.values().toArray(new String[0]);
    }

    public String[] getAllNames() {
        return nameToPhone.keySet().toArray(new String[0]);
    }

    public String[] getNamesByPrefix(String prefix) {
        String p = prefix == null ? "" : prefix.toLowerCase();
        return nameToPhone.keySet().stream()
                .filter(n -> n.toLowerCase().startsWith(p))
                .toArray(String[]::new);
    }

    @Override
    public String toString() {
        if (nameToPhone.isEmpty()) return "Справочник пуст";
        StringBuilder sb = new StringBuilder("Справочник:\n");
        for (Map.Entry<String, String> e : nameToPhone.entrySet()) {
            sb.append("  ").append(e.getValue()).append(" - ").append(e.getKey()).append("\n");
        }
        return sb.toString();
    }
}
