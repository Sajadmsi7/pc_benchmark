package com.example.pc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HardwareManager {

    // ==========================================
    // دیتابیس پردازنده‌ها (CPU Database)
    // ==========================================
    public static final Map<String, Integer> cpuDatabase = new HashMap<>();
    static {
        // Intel 14th Gen
        cpuDatabase.put("Intel Core i9-14900K", 99);
        cpuDatabase.put("Intel Core i7-14700K", 92);
        cpuDatabase.put("Intel Core i5-14600K", 86);

        // Intel 13th Gen
        cpuDatabase.put("Intel Core i9-13900K", 98);
        cpuDatabase.put("Intel Core i7-13700K", 90);
        cpuDatabase.put("Intel Core i5-13600K", 85);
        cpuDatabase.put("Intel Core i5-13400F", 75);
        cpuDatabase.put("Intel Core i3-13100F", 60);

        // Intel 12th Gen
        cpuDatabase.put("Intel Core i9-12900K", 92);
        cpuDatabase.put("Intel Core i7-12700K", 85);
        cpuDatabase.put("Intel Core i5-12600K", 78);
        cpuDatabase.put("Intel Core i5-12400F", 70);

        // Intel 11th Gen
        cpuDatabase.put("Intel Core i9-11900K", 80);
        cpuDatabase.put("Intel Core i7-11700K", 75);
        cpuDatabase.put("Intel Core i5-11600K", 68);

        // Intel 10th Gen
        cpuDatabase.put("Intel Core i9-10900K", 75);
        cpuDatabase.put("Intel Core i7-10700K", 70);
        cpuDatabase.put("Intel Core i5-10600K", 62);
        cpuDatabase.put("Intel Core i3-10100F", 45);

        // Intel 9th Gen
        cpuDatabase.put("Intel Core i9-9900K", 70);
        cpuDatabase.put("Intel Core i7-9700K", 65);
        cpuDatabase.put("Intel Core i5-9600K", 55);

        // Intel 8th Gen
        cpuDatabase.put("Intel Core i7-8700K", 60);
        cpuDatabase.put("Intel Core i5-8600K", 50);
        cpuDatabase.put("Intel Core i3-8100", 35);

        // Intel 7th Gen & Older
        cpuDatabase.put("Intel Core i7-7700K", 50);
        cpuDatabase.put("Intel Core i5-7600K", 40);
        cpuDatabase.put("Intel Core i7-6700K", 45);
        cpuDatabase.put("Intel Core i5-6600K", 38);
        cpuDatabase.put("Intel Core i7-4790K", 40);
        cpuDatabase.put("Intel Core i5-4690K", 32);

        // AMD Ryzen 7000 Series
        cpuDatabase.put("AMD Ryzen 9 7950X", 97);
        cpuDatabase.put("AMD Ryzen 9 7900X", 94);
        cpuDatabase.put("AMD Ryzen 7 7800X3D", 96);
        cpuDatabase.put("AMD Ryzen 7 7700X", 88);
        cpuDatabase.put("AMD Ryzen 5 7600X", 82);

        // AMD Ryzen 5000 Series
        cpuDatabase.put("AMD Ryzen 9 5950X", 90);
        cpuDatabase.put("AMD Ryzen 9 5900X", 85);
        cpuDatabase.put("AMD Ryzen 7 5800X3D", 82);
        cpuDatabase.put("AMD Ryzen 7 5800X", 78);
        cpuDatabase.put("AMD Ryzen 5 5600X", 70);

        // AMD Ryzen 3000/2000/1000 Series
        cpuDatabase.put("AMD Ryzen 9 3950X", 80);
        cpuDatabase.put("AMD Ryzen 9 3900X", 75);
        cpuDatabase.put("AMD Ryzen 7 3700X", 65);
        cpuDatabase.put("AMD Ryzen 5 3600", 55);
        cpuDatabase.put("AMD Ryzen 7 2700X", 55);
        cpuDatabase.put("AMD Ryzen 5 2600", 45);
        cpuDatabase.put("AMD Ryzen 7 1800X", 50);
        cpuDatabase.put("AMD Ryzen 5 1600", 40);
        cpuDatabase.put("AMD FX-8350", 25);
        cpuDatabase.put("AMD FX-6300", 20);
    }

    // ==========================================
    // دیتابیس کارت گرافیک‌ها (GPU Database)
    // ==========================================
    public static final Map<String, Integer> gpuDatabase = new HashMap<>();
    static {
        // NVIDIA RTX 40 Series
        gpuDatabase.put("NVIDIA RTX 4090", 100);
        gpuDatabase.put("NVIDIA RTX 4080 Super", 95);
        gpuDatabase.put("NVIDIA RTX 4080", 90);
        gpuDatabase.put("NVIDIA RTX 4070 Ti Super", 85);
        gpuDatabase.put("NVIDIA RTX 4070 Ti", 82);
        gpuDatabase.put("NVIDIA RTX 4070", 80);
        gpuDatabase.put("NVIDIA RTX 4060 Ti", 65);
        gpuDatabase.put("NVIDIA RTX 4060", 58);

        // NVIDIA RTX 30 Series
        gpuDatabase.put("NVIDIA RTX 3090 Ti", 92);
        gpuDatabase.put("NVIDIA RTX 3090", 88);
        gpuDatabase.put("NVIDIA RTX 3080 Ti", 85);
        gpuDatabase.put("NVIDIA RTX 3080", 80);
        gpuDatabase.put("NVIDIA RTX 3070 Ti", 70);
        gpuDatabase.put("NVIDIA RTX 3070", 65);
        gpuDatabase.put("NVIDIA RTX 3060 Ti", 55);
        gpuDatabase.put("NVIDIA RTX 3060", 48);
        gpuDatabase.put("NVIDIA RTX 3050", 35);

        // NVIDIA RTX 20 Series & Older
        gpuDatabase.put("NVIDIA RTX 2080 Ti", 72);
        gpuDatabase.put("NVIDIA RTX 2080 Super", 65);
        gpuDatabase.put("NVIDIA RTX 2070 Super", 58);
        gpuDatabase.put("NVIDIA RTX 2060", 40);
        gpuDatabase.put("NVIDIA GTX 1660 Super", 33);
        gpuDatabase.put("NVIDIA GTX 1650", 20);
        gpuDatabase.put("NVIDIA GTX 1080 Ti", 55);
        gpuDatabase.put("NVIDIA GTX 1080", 45);
        gpuDatabase.put("NVIDIA GTX 1070", 35);
        gpuDatabase.put("NVIDIA GTX 1060 6GB", 28);
        gpuDatabase.put("NVIDIA GTX 1050 Ti", 15);
        gpuDatabase.put("NVIDIA GTX 980 Ti", 35);
        gpuDatabase.put("NVIDIA GTX 970", 22);

        // AMD Radeon RX 7000 Series
        gpuDatabase.put("AMD Radeon RX 7900 XTX", 92);
        gpuDatabase.put("AMD Radeon RX 7900 XT", 85);
        gpuDatabase.put("AMD Radeon RX 7800 XT", 81);
        gpuDatabase.put("AMD Radeon RX 7700 XT", 70);
        gpuDatabase.put("AMD Radeon RX 7600", 55);

        // AMD Radeon RX 6000/5000/Older
        gpuDatabase.put("AMD Radeon RX 6950 XT", 85);
        gpuDatabase.put("AMD Radeon RX 6900 XT", 80);
        gpuDatabase.put("AMD Radeon RX 6800 XT", 75);
        gpuDatabase.put("AMD Radeon RX 6700 XT", 60);
        gpuDatabase.put("AMD Radeon RX 6600 XT", 45);
        gpuDatabase.put("AMD Radeon RX 5700 XT", 50);
        gpuDatabase.put("AMD Radeon RX 5600 XT", 40);
        gpuDatabase.put("AMD Radeon RX 580", 22);

        // Intel & Integrated
        gpuDatabase.put("Intel Arc A770", 55);
        gpuDatabase.put("Intel Arc A750", 50);
        gpuDatabase.put("Integrated Graphics", 10);
    }

    // ==========================================
    // دیتابیس پیشنهادات (Profile Recommendations)
    // شامل: گیمینگ، ادیت، برنامه‌نویسی، اداری
    // با ذکر وضعیت قیمت (Budget, Value, High-End)
    // ==========================================
    public static final Map<String, Profile> profileDatabase = new HashMap<>();
    static {
        // --- GAMING ---

        // Gaming: Budget (ارزان و اقتصادی)
        profileDatabase.put("Gaming (Budget)", new Profile(
            "💲 Low Price - 1080p Gaming Entry",
            "Intel Core i5-12400F",
            "NVIDIA RTX 4060",
            "16GB DDR4",
            "1TB NVMe (Gen 3)",
            "B760M Motherboard"
        ));

        // Gaming: Value (بهترین ارزش خرید - پیشنهاد ما)
        profileDatabase.put("Gaming (Value)", new Profile(
            "💎 Best Value - 1440p High FPS (Cost-Effective)",
            "Intel Core i5-13600K",
            "NVIDIA RTX 4070 Super",
            "32GB DDR5",
            "2TB NVMe (Gen 4)",
            "Z790 Motherboard"
        ));

        // Gaming: High-End (گران قیمت)
        profileDatabase.put("Gaming (Ultra)", new Profile(
            "🔥 High Price - 4K Ultimate Experience",
            "AMD Ryzen 7 7800X3D",
            "NVIDIA RTX 4090",
            "64GB DDR5",
            "4TB NVMe (Gen 5)",
            "X670E Motherboard"
        ));


        // --- CONTENT CREATION / EDITING ---

        // Editing: Budget
        profileDatabase.put("Editing (Budget)", new Profile(
            "💲 Low Price - FHD Video Editing / Graphic Design",
            "AMD Ryzen 7 5700X",
            "NVIDIA RTX 3060 12GB",
            "32GB DDR4",
            "1TB NVMe",
            "B550 Motherboard"
        ));

        // Editing: Pro (ارزش خرید بالا برای کار حرفه‌ای)
        profileDatabase.put("Editing (Pro)", new Profile(
            "💎 Best Value - 4K Editing & Motion Graphics",
            "Intel Core i7-14700K",
            "NVIDIA RTX 4070 Ti Super",
            "64GB DDR5",
            "2TB Samsung 990 Pro",
            "Z790 Creator WiFi"
        ));

        // Editing: Workstation
        profileDatabase.put("Editing (Max)", new Profile(
            "🔥 High Price - 3D Rendering & Heavy VFX",
            "AMD Ryzen 9 7950X",
            "NVIDIA RTX 4090",
            "128GB DDR5",
            "8TB RAID 0 NVMe",
            "ProArt X670E"
        ));


        // --- PROGRAMMING / DEV ---

        // Programming: Web/Mobile (به صرفه)
        profileDatabase.put("Dev (Web/Mobile)", new Profile(
            "💎 Best Value - Android/Web Development",
            "Intel Core i5-13500",
            "Integrated (or RTX 3050)",
            "32GB DDR5",
            "1TB NVMe",
            "B760 Motherboard"
        ));

        // Programming: AI/ML (گران)
        profileDatabase.put("Dev (AI/ML)", new Profile(
            "🔥 High Price - Machine Learning / Deep Learning",
            "AMD Ryzen 9 7950X",
            "Dual NVIDIA RTX 4090 (or Single)",
            "128GB DDR5",
            "4TB NVMe High Speed",
            "X670E Workstation"
        ));


        // --- OFFICE / HOME ---

        // Office: Budget (خیلی ارزان)
        profileDatabase.put("Office (Basic)", new Profile(
            "💲 Lowest Price - Daily Tasks & Web",
            "Intel Core i3-12100",
            "Integrated Graphics",
            "8GB DDR4",
            "512GB SATA SSD",
            "H610 Motherboard"
        ));

        // Office: Multitasking (ارزش خرید)
        profileDatabase.put("Office (Pro)", new Profile(
            "💎 Cost-Effective - Heavy Multitasking",
            "Intel Core i5-12400",
            "Integrated Graphics",
            "16GB DDR4",
            "1TB NVMe",
            "B760M Motherboard"
        ));
    }

    // ==========================================
    // متدهای دریافت امتیاز (Get Score Methods)
    // ==========================================

    public static int getCpuScore(String cpuName) {
        if (cpuName == null) return 0;
        return cpuDatabase.getOrDefault(cpuName, 50);
    }

    public static int getGpuScore(String gpuName) {
        if (gpuName == null) return 0;
        return gpuDatabase.getOrDefault(gpuName, 40);
    }

    public static int getRamScore(int ramSizeGB) {
        if (ramSizeGB <= 0) return 0;
        int score = ramSizeGB * 3;
        if (score < 20) score = 20;
        return Math.min(score, 100);
    }

    public static int getDiskScore(String diskType) {
        if (diskType == null) return 20;
        switch (diskType) {
            case "NVMe SSD": return 100;
            case "SATA SSD": return 60;
            case "HDD 5400/7200RPM": return 20;
            default: return 30;
        }
    }

    // ==========================================
    // محاسبات اصلی (Calculation Logic)
    // ==========================================

    public static Scores calculateScores(int cpuScore, int gpuScore, int ramScore, int diskScore) {
        double desktop = (cpuScore * 0.4) + (ramScore * 0.3) + (diskScore * 0.3);
        double gaming = (gpuScore * 0.6) + (cpuScore * 0.25) + (ramScore * 0.1) + (diskScore * 0.05);
        double editing = (cpuScore * 0.5) + (ramScore * 0.3) + (gpuScore * 0.15) + (diskScore * 0.05);

        return new Scores(
                Math.min(100, desktop),
                Math.min(100, gaming),
                Math.min(100, editing)
        );
    }

    public static GameFps estimateGameFps(double gamingScore) {
        int cyberpunk = (int) (gamingScore * 0.8);
        int cod = (int) (gamingScore * 1.4);
        int gta = (int) (gamingScore * 1.2);
        return new GameFps(cyberpunk, cod, gta);
    }

    public static List<GameData> getDetailedGameBenchmarks(double gamingScore) {
        List<GameData> games = new ArrayList<>();
        games.add(new GameData("Cyberpunk 2077", (int)(gamingScore * 0.8), "Heavy AAA"));
        games.add(new GameData("Alan Wake 2", (int)(gamingScore * 0.7), "Heavy AAA"));
        games.add(new GameData("CS:GO 2", (int)(gamingScore * 3.5), "eSports"));
        games.add(new GameData("Valorant", (int)(gamingScore * 3.2), "eSports"));
        games.add(new GameData("Fortnite", (int)(gamingScore * 2.0), "eSports"));
        games.add(new GameData("GTA V", (int)(gamingScore * 1.2), "Popular"));
        games.add(new GameData("Red Dead Redemption 2", (int)(gamingScore * 0.9), "Popular"));
        return games;
    }

    // ==========================================
    // کلاس‌های مدل (Inner Classes)
    // ==========================================

    public static class Scores {
        public double desktop;
        public double gaming;
        public double editing;

        public Scores(double desktop, double gaming, double editing) {
            this.desktop = desktop;
            this.gaming = gaming;
            this.editing = editing;
        }
    }

    public static class GameFps {
        public int cyberpunk;
        public int cod;
        public int gta;

        public GameFps(int cyberpunk, int cod, int gta) {
            this.cyberpunk = cyberpunk;
            this.cod = cod;
            this.gta = gta;
        }
    }

    public static class GameData {
        public String name;
        public int fps;
        public String category;

        public GameData(String name, int fps, String category) {
            this.name = name;
            this.fps = fps;
            this.category = category;
        }
    }

    public static class Profile {
        public String tagline;
        public String recommendedCpu;
        public String recommendedGpu;
        public String recommendedRam;
        public String recommendedDisk;
        public String recommendedModels;

        public Profile(String tagline, String cpu, String gpu, String ram, String disk, String models) {
            this.tagline = tagline;
            this.recommendedCpu = cpu;
            this.recommendedGpu = gpu;
            this.recommendedRam = ram;
            this.recommendedDisk = disk;
            this.recommendedModels = models;
        }
    }
}
