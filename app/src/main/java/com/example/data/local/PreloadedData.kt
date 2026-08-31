package com.example.data.local

import com.example.data.model.*

object PreloadedData {

    val sampleRegions: List<RegionLocation> = listOf(
        RegionLocation(
            id = "region_all_india",
            name = "All India",
            state = "Pan-India Network",
            country = "India",
            currencySymbol = "₹",
            isPanIndia = true,
            pincodes = listOf("110001", "400001", "560001", "500001", "600001", "700001", "411001", "380001", "682001")
        ),
        RegionLocation(
            id = "region_bengaluru",
            name = "Bengaluru",
            state = "Karnataka",
            country = "India",
            currencySymbol = "₹",
            isPanIndia = false,
            pincodes = listOf("560001", "560034", "560038", "560041", "560066", "560100")
        ),
        RegionLocation(
            id = "region_delhi_ncr",
            name = "Delhi NCR",
            state = "Delhi / NCR",
            country = "India",
            currencySymbol = "₹",
            isPanIndia = false,
            pincodes = listOf("110001", "110025", "110092", "122001", "201301")
        ),
        RegionLocation(
            id = "region_mumbai",
            name = "Mumbai",
            state = "Maharashtra",
            country = "India",
            currencySymbol = "₹",
            isPanIndia = false,
            pincodes = listOf("400001", "400050", "400053", "400076", "400098")
        ),
        RegionLocation(
            id = "region_hyderabad",
            name = "Hyderabad",
            state = "Telangana",
            country = "India",
            currencySymbol = "₹",
            isPanIndia = false,
            pincodes = listOf("500001", "500034", "500081", "500084")
        ),
        RegionLocation(
            id = "region_chennai",
            name = "Chennai",
            state = "Tamil Nadu",
            country = "India",
            currencySymbol = "₹",
            isPanIndia = false,
            pincodes = listOf("600001", "600040", "600096", "600113")
        ),
        RegionLocation(
            id = "region_kolkata",
            name = "Kolkata",
            state = "West Bengal",
            country = "India",
            currencySymbol = "₹",
            isPanIndia = false,
            pincodes = listOf("700001", "700016", "700029", "700091")
        ),
        RegionLocation(
            id = "region_pune",
            name = "Pune",
            state = "Maharashtra",
            country = "India",
            currencySymbol = "₹",
            isPanIndia = false,
            pincodes = listOf("411001", "411004", "411014", "411057")
        ),
        RegionLocation(
            id = "region_ahmedabad",
            name = "Ahmedabad",
            state = "Gujarat",
            country = "India",
            currencySymbol = "₹",
            isPanIndia = false,
            pincodes = listOf("380001", "380015", "380054")
        ),
        RegionLocation(
            id = "region_kochi",
            name = "Kochi",
            state = "Kerala",
            country = "India",
            currencySymbol = "₹",
            isPanIndia = false,
            pincodes = listOf("682001", "682016", "682024")
        ),
        RegionLocation(
            id = "region_jaipur",
            name = "Jaipur",
            state = "Rajasthan",
            country = "India",
            currencySymbol = "₹",
            isPanIndia = false,
            pincodes = listOf("302001", "302015", "302020")
        ),
        RegionLocation(
            id = "region_chandigarh",
            name = "Chandigarh",
            state = "Punjab / Haryana",
            country = "India",
            currencySymbol = "₹",
            isPanIndia = false,
            pincodes = listOf("160017", "160022", "160036")
        ),
        RegionLocation(
            id = "region_us_sf",
            name = "San Francisco",
            state = "California",
            country = "USA",
            currencySymbol = "$",
            isPanIndia = false,
            pincodes = listOf("94102", "94103", "94107")
        )
    )

    val sampleMedications: List<Medication> = listOf(
        Medication(
            id = "med_dolo650",
            genericName = "Paracetamol 650mg",
            brandNames = listOf("Dolo 650", "Calpol 650", "Crocin 650", "Pacimol 650", "Tylenol"),
            therapeuticClass = "Analgesic & Antipyretic",
            dosageForms = listOf("Tablet 650mg", "Tablet 500mg", "Oral Drops 100mg/mL", "Syrup 250mg/5mL"),
            strength = "650mg",
            isPrescriptionRequired = false,
            commonIndications = listOf("Fever reduction", "Body ache & headache", "Viral flu symptoms", "Post-vaccination pain"),
            shortageLevel = ShortageLevel.NORMAL,
            substitutes = listOf("Ibuprofen 400mg", "Mefenamic Acid 500mg", "Crocin Advance"),
            foodAlcoholNotes = "Take after food or with warm water. Maximum 4 tablets (2600mg) per 24 hours. Strictly avoid alcohol to safeguard liver health.",
            pregnancyRiskCategory = "Category B (Safe under medical guidance in pregnancy)"
        ),
        Medication(
            id = "med_augmentin625",
            genericName = "Amoxicillin + Potassium Clavulanate",
            brandNames = listOf("Augmentin 625 Duo", "Moxikind-CV 625", "Clavam 625", "Sensiclav 625"),
            therapeuticClass = "Penicillin Antibiotic + Beta-Lactamase Inhibitor",
            dosageForms = listOf("Tablet 625mg Duo", "Dry Syrup 228.5mg/5mL", "Tablet 1000mg"),
            strength = "625mg (500mg + 125mg)",
            isPrescriptionRequired = true,
            commonIndications = listOf("Lower respiratory tract infections", "Bacterial sinusitis & ENT", "Skin & soft tissue infections", "Dental abscess"),
            shortageLevel = ShortageLevel.MONITOR,
            substitutes = listOf("Cefuroxime Axetil 500mg (Ceftum)", "Azithromycin 500mg (Azithral)", "Cefpodoxime 200mg (Gudcef)"),
            foodAlcoholNotes = "Take strictly at the start of a meal to enhance absorption and minimize gastrointestinal intolerance. Complete the full 5-7 day course.",
            pregnancyRiskCategory = "Category B"
        ),
        Medication(
            id = "med_azithral500",
            genericName = "Azithromycin 500mg",
            brandNames = listOf("Azithral 500", "Azee 500", "Zithrox 500", "Z-Pak"),
            therapeuticClass = "Macrolide Antibiotic",
            dosageForms = listOf("Tablet 500mg", "Tablet 250mg", "Oral Suspension 200mg/5mL"),
            strength = "500mg",
            isPrescriptionRequired = true,
            commonIndications = listOf("Community-acquired pneumonia", "Tonsillitis & Pharyngitis", "Typhoid fever adjunct", "Urogenital infections"),
            shortageLevel = ShortageLevel.NORMAL,
            substitutes = listOf("Clarithromycin 500mg (Claribid)", "Doxycycline 100mg (Dox-1-L)", "Augmentin 625"),
            foodAlcoholNotes = "Take 1 hour before or 2 hours after meals. Do not take with magnesium/aluminum antacids simultaneously.",
            pregnancyRiskCategory = "Category B"
        ),
        Medication(
            id = "med_pan_d",
            genericName = "Pantoprazole + Domperidone",
            brandNames = listOf("Pan-D", "Pantocid-D", "Pantosec-D", "Dompan"),
            therapeuticClass = "Proton Pump Inhibitor + Prokinetic",
            dosageForms = listOf("Capsule SR (40mg+30mg)", "Tablet (40mg+10mg)"),
            strength = "40mg + 30mg SR",
            isPrescriptionRequired = true,
            commonIndications = listOf("Gastroesophageal Reflux (GERD)", "Acid hyperacidity & heartburn", "Gastric nausea & vomiting", "Dyspepsia"),
            shortageLevel = ShortageLevel.NORMAL,
            substitutes = listOf("Rabeprazole + Domperidone (Rablet-D)", "Esomeprazole + Domperidone (Nexpro-D)", "Omeprazole (Omez)"),
            foodAlcoholNotes = "Take once daily in the morning on an empty stomach, at least 30-60 minutes before breakfast.",
            pregnancyRiskCategory = "Category C"
        ),
        Medication(
            id = "med_glycomet_gp",
            genericName = "Glimepiride + Metformin HCl",
            brandNames = listOf("Glycomet-GP 1", "Glycomet-GP 2", "Amaryl M", "Gemer 2"),
            therapeuticClass = "Sulfonylurea + Biguanide Antidiabetic",
            dosageForms = listOf("Tablet (1mg+500mg PR)", "Tablet (2mg+500mg PR)", "Tablet Forte (2mg+1000mg)"),
            strength = "1mg + 500mg PR",
            isPrescriptionRequired = true,
            commonIndications = listOf("Type 2 Diabetes Mellitus glycemic control", "Postprandial hyperglycemia control"),
            shortageLevel = ShortageLevel.NORMAL,
            substitutes = listOf("Teneligliptin + Metformin (Ziten-M)", "Vildagliptin + Metformin (Galvus Met)", "Glimepiride 1mg + Metformin 500mg (Jan Aushadhi)"),
            foodAlcoholNotes = "Take with or immediately after the main meal (breakfast/lunch). Strictly avoid skipping meals to avoid hypoglycemia.",
            pregnancyRiskCategory = "Category C (Insulin preferred during gestation)"
        ),
        Medication(
            id = "med_telma40",
            genericName = "Telmisartan 40mg",
            brandNames = listOf("Telma 40", "Telmikind 40", "Sartel 40", "Micardis"),
            therapeuticClass = "Angiotensin II Receptor Blocker (ARB Antihypertensive)",
            dosageForms = listOf("Tablet 20mg", "Tablet 40mg", "Tablet 80mg", "Combo with Amlodipine (Telma-AM)"),
            strength = "40mg",
            isPrescriptionRequired = true,
            commonIndications = listOf("Essential Hypertension", "Cardiovascular event reduction in high-risk patients", "Diabetic nephropathy protection"),
            shortageLevel = ShortageLevel.NORMAL,
            substitutes = listOf("Losartan 50mg (Losacar)", "Olmesartan 20mg (Olmecip)", "Ramipril 5mg (Cardace)"),
            foodAlcoholNotes = "Can be taken with or without food at the same time each day. Avoid excessive potassium-rich supplements.",
            pregnancyRiskCategory = "Category D (Contraindicated in 2nd and 3rd trimesters)"
        ),
        Medication(
            id = "med_montair_lc",
            genericName = "Montelukast + Levocetirizine",
            brandNames = listOf("Montair-LC", "Telekast-L", "Montek-LC", "Levocet-M"),
            therapeuticClass = "Leukotriene Receptor Antagonist + Antihistamine",
            dosageForms = listOf("Tablet (10mg+5mg)", "Kid Syrup / Chewable (4mg+2.5mg)"),
            strength = "10mg + 5mg",
            isPrescriptionRequired = true,
            commonIndications = listOf("Allergic rhinitis & seasonal pollen allergies", "Chronic urticaria", "Allergic asthma maintenance"),
            shortageLevel = ShortageLevel.NORMAL,
            substitutes = listOf("Bilastine + Montelukast (Bilaxten-M)", "Fexofenadine 120mg (Allegra)", "Levocetirizine 5mg (Vozet)"),
            foodAlcoholNotes = "Best taken in the evening or before bedtime as it may induce mild drowsiness. Avoid alcohol.",
            pregnancyRiskCategory = "Category B"
        ),
        Medication(
            id = "med_rybelsus",
            genericName = "Semaglutide Oral Tablet / GLP-1",
            brandNames = listOf("Rybelsus 3mg/7mg/14mg", "Ozempic", "Wegovy"),
            therapeuticClass = "GLP-1 Receptor Agonist",
            dosageForms = listOf("Oral Tablet 3mg", "Oral Tablet 7mg", "Oral Tablet 14mg", "Subcutaneous Pen 1mg/dose"),
            strength = "7mg",
            isPrescriptionRequired = true,
            commonIndications = listOf("Type 2 Diabetes Mellitus", "Weight management in metabolic syndrome", "HbA1c reduction"),
            shortageLevel = ShortageLevel.CRITICAL_STOCKOUT,
            substitutes = listOf("Tirzepatide (Mounjaro)", "Dulaglutide (Trulicity)", "Dapagliflozin 10mg (Forxiga)"),
            foodAlcoholNotes = "Take on an empty stomach upon waking with not more than 120 mL (half cup) of plain water. Wait at least 30 minutes before eating or taking other oral medications.",
            pregnancyRiskCategory = "Contraindicated in pregnancy"
        ),
        Medication(
            id = "med_budecort",
            genericName = "Budesonide Respules / Inhaler",
            brandNames = listOf("Budecort 0.5mg Respules", "Budecort 200 Inhaler", "Pulmicort", "Foracort (combo)"),
            therapeuticClass = "Inhaled Corticosteroid (ICS)",
            dosageForms = listOf("Respules 0.5mg/2mL", "Respules 1mg/2mL", "Inhaler 200mcg/puff"),
            strength = "0.5mg/2mL",
            isPrescriptionRequired = true,
            commonIndications = listOf("Bronchial asthma maintenance", "Croup in pediatrics", "COPD maintenance therapy"),
            shortageLevel = ShortageLevel.MONITOR,
            substitutes = listOf("Beclomethasone (Aerocort)", "Fluticasone (Flohale)", "Levolin Respules (Bronchodilator)"),
            foodAlcoholNotes = "Rinse mouth thoroughly with water and spit out after inhalation to prevent oral candidiasis (thrush) and hoarseness.",
            pregnancyRiskCategory = "Category B (Safest ICS in pregnancy)"
        ),
        Medication(
            id = "med_amoxicillin",
            genericName = "Amoxicillin",
            brandNames = listOf("Amoxil", "Mox 500", "Novamox 500", "Moxatag"),
            therapeuticClass = "Penicillin Antibiotic",
            dosageForms = listOf("Capsule 500mg", "Oral Suspension 250mg/5mL", "Tablet 875mg"),
            strength = "500mg",
            isPrescriptionRequired = true,
            commonIndications = listOf("Bacterial infections", "Otitis media (ear)", "Strep throat", "Chest infection"),
            shortageLevel = ShortageLevel.CRITICAL_STOCKOUT,
            substitutes = listOf("Cefdinir 300mg", "Azithromycin 500mg", "Augmentin 625 Duo", "Cephalexin 500mg"),
            foodAlcoholNotes = "Can be taken with or without food. Avoid alcohol as it may worsen gastrointestinal side effects.",
            pregnancyRiskCategory = "Category B (Generally Safe)"
        ),
        Medication(
            id = "med_lisinopril",
            genericName = "Lisinopril",
            brandNames = listOf("Prinivil", "Zestril", "Lipril 5/10/20"),
            therapeuticClass = "ACE Inhibitor (Antihypertensive)",
            dosageForms = listOf("Tablet 10mg", "Tablet 20mg", "Tablet 40mg"),
            strength = "20mg",
            isPrescriptionRequired = true,
            commonIndications = listOf("Hypertension", "Heart failure", "Post-myocardial infarction recovery"),
            shortageLevel = ShortageLevel.NORMAL,
            substitutes = listOf("Telmisartan 40mg (Telma)", "Ramipril 5mg (Cardace)", "Enalapril 10mg (Envas)"),
            foodAlcoholNotes = "Avoid high-potassium salt substitutes. Alcohol may cause sudden blood pressure drops.",
            pregnancyRiskCategory = "Category D"
        ),
        Medication(
            id = "med_atorvastatin",
            genericName = "Atorvastatin",
            brandNames = listOf("Atorva 20", "Lipitor", "Storvas", "Tonact"),
            therapeuticClass = "HMG-CoA Reductase Inhibitor (Statin)",
            dosageForms = listOf("Tablet 10mg", "Tablet 20mg", "Tablet 40mg", "Tablet 80mg"),
            strength = "20mg",
            isPrescriptionRequired = true,
            commonIndications = listOf("Hypercholesterolemia", "Cardiovascular disease prevention", "Atherosclerosis"),
            shortageLevel = ShortageLevel.NORMAL,
            substitutes = listOf("Rosuvastatin 10mg (Rosuvas)", "Pitavastatin 2mg"),
            foodAlcoholNotes = "Best taken at bedtime. Avoid excessive grapefruit intake.",
            pregnancyRiskCategory = "Category X (Contraindicated)"
        ),
        Medication(
            id = "med_metformin",
            genericName = "Metformin HCl",
            brandNames = listOf("Glycomet 500/1000", "Glucophage", "Obimet", "Cetapin-XR"),
            therapeuticClass = "Biguanide (Antidiabetic)",
            dosageForms = listOf("Tablet 500mg", "Extended-Release 750mg", "Tablet 1000mg"),
            strength = "500mg ER",
            isPrescriptionRequired = true,
            commonIndications = listOf("Type 2 Diabetes Mellitus", "PCOS insulin resistance", "Prediabetes management"),
            shortageLevel = ShortageLevel.MONITOR,
            substitutes = listOf("Vildagliptin 50mg (Galvus)", "Dapagliflozin 10mg (Forxiga)", "Jan Aushadhi Metformin 500"),
            foodAlcoholNotes = "Take with meals to reduce gastrointestinal upset. Strictly limit binge alcohol consumption.",
            pregnancyRiskCategory = "Category B"
        ),
        Medication(
            id = "med_warfarin",
            genericName = "Warfarin Sodium",
            brandNames = listOf("Coumadin", "Warf 5", "Uniwarfarin"),
            therapeuticClass = "Vitamin K Antagonist Anticoagulant",
            dosageForms = listOf("Tablet 2mg", "Tablet 2.5mg", "Tablet 5mg"),
            strength = "5mg",
            isPrescriptionRequired = true,
            commonIndications = listOf("Deep vein thrombosis", "Pulmonary embolism", "Atrial fibrillation thromboembolism prophylaxis"),
            shortageLevel = ShortageLevel.NORMAL,
            substitutes = listOf("Apixaban 5mg (Eliquis)", "Rivaroxaban 20mg (Xarelto)"),
            foodAlcoholNotes = "Maintain consistent dietary intake of green leafy vegetables. Avoid acute heavy alcohol.",
            pregnancyRiskCategory = "Category X"
        ),
        Medication(
            id = "med_ibuprofen",
            genericName = "Ibuprofen",
            brandNames = listOf("Brufen 400", "Combiflam (combo)", "Advil"),
            therapeuticClass = "NSAID (Nonsteroidal Anti-inflammatory)",
            dosageForms = listOf("Tablet 200mg", "Tablet 400mg", "Tablet 600mg", "Suspension 100mg/5mL"),
            strength = "400mg",
            isPrescriptionRequired = false,
            commonIndications = listOf("Pain relief", "Inflammation", "Fever reduction", "Headaches", "Osteoarthritis"),
            shortageLevel = ShortageLevel.NORMAL,
            substitutes = listOf("Paracetamol 650mg (Dolo)", "Naproxen 250mg (Naprosyn)"),
            foodAlcoholNotes = "Take after meals to minimize GI irritation. Avoid alcohol.",
            pregnancyRiskCategory = "Avoid in 3rd trimester"
        ),
        Medication(
            id = "med_omeprazole",
            genericName = "Omeprazole",
            brandNames = listOf("Omez 20", "Prilosec", "Ocid 20"),
            therapeuticClass = "Proton Pump Inhibitor (PPI)",
            dosageForms = listOf("Delayed-Release Capsule 20mg", "Capsule 40mg"),
            strength = "20mg",
            isPrescriptionRequired = false,
            commonIndications = listOf("GERD", "Gastric ulcers", "Acid reflux", "Zollinger-Ellison syndrome"),
            shortageLevel = ShortageLevel.NORMAL,
            substitutes = listOf("Pantoprazole 40mg (Pan 40)", "Rabeprazole 20mg (Rablet)"),
            foodAlcoholNotes = "Take 30-60 minutes before breakfast.",
            pregnancyRiskCategory = "Category C"
        ),
        Medication(
            id = "med_albuterol",
            genericName = "Salbutamol / Levosalbutamol",
            brandNames = listOf("Asthalin Inhaler 100mcg", "Levolin Inhaler 50mcg", "Ventolin"),
            therapeuticClass = "Short-Acting Beta-2 Agonist (Bronchodilator)",
            dosageForms = listOf("Inhaler 100mcg/actuation", "Respules 1.25mg/2.5mL"),
            strength = "100mcg",
            isPrescriptionRequired = true,
            commonIndications = listOf("Acute asthma bronchospasm", "COPD acute relief", "Wheezing"),
            shortageLevel = ShortageLevel.MODERATE_SHORTAGE,
            substitutes = listOf("Levosalbutamol Inhaler (Levolin)", "Ipratropium Inhaler (Ipravent)"),
            foodAlcoholNotes = "Limit excessive caffeine intake.",
            pregnancyRiskCategory = "Category C"
        ),
        Medication(
            id = "med_sertraline",
            genericName = "Sertraline HCl",
            brandNames = listOf("Sertima 50", "Daxid 50", "Zoloft"),
            therapeuticClass = "SSRI Antidepressant",
            dosageForms = listOf("Tablet 25mg", "Tablet 50mg", "Tablet 100mg"),
            strength = "50mg",
            isPrescriptionRequired = true,
            commonIndications = listOf("Major depressive disorder", "Panic disorder", "OCD", "PTSD", "Social anxiety"),
            shortageLevel = ShortageLevel.NORMAL,
            substitutes = listOf("Escitalopram 10mg (Nexito)", "Fluoxetine 20mg (Flunil)"),
            foodAlcoholNotes = "Avoid herbal St. John's Wort and alcohol.",
            pregnancyRiskCategory = "Category C"
        ),
        Medication(
            id = "med_levothyroxine",
            genericName = "Levothyroxine Sodium",
            brandNames = listOf("Thyronorm 50mcg", "Eltroxin 50", "Thyrox 50"),
            therapeuticClass = "Thyroid Hormone Replacement",
            dosageForms = listOf("Tablet 25mcg", "Tablet 50mcg", "Tablet 75mcg", "Tablet 100mcg", "Tablet 125mcg"),
            strength = "50mcg",
            isPrescriptionRequired = true,
            commonIndications = listOf("Hypothyroidism", "Thyroidectomy maintenance", "Goitre prevention"),
            shortageLevel = ShortageLevel.NORMAL,
            substitutes = listOf("Eltroxin", "Thyrox", "Euthyrox"),
            foodAlcoholNotes = "Take strictly on an empty stomach with a full glass of water, 30–60 minutes before breakfast.",
            pregnancyRiskCategory = "Category A (Safe and required during pregnancy)"
        )
    )

    val samplePharmacies: List<Pharmacy> = listOf(
        // Pan-India Central Network Hub (covers all pin-codes across India)
        Pharmacy(
            id = "pharma_pan_india_hub",
            name = "Pan-India Express Rx Logistics Network",
            chainType = "Pan-India Hub",
            address = "Central Pharmaceutical Fulfilment Hub • 19,000+ PIN Codes Covered Nationwide",
            city = "All India (Nationwide Network)",
            state = "Pan-India",
            regionId = "region_all_india",
            pincode = "PAN-INDIA",
            phone = "+91 1800 200 3000",
            distanceKm = 0.5,
            latitude = 20.5937,
            longitude = 78.9629,
            hours = "24x7 Express Delivery Across India",
            is24Hours = true,
            hasDriveThru = true,
            pharmacistBadge = true,
            confidenceScore = 99,
            inventory = mapOf(
                "med_dolo650" to PharmacyItemStock("med_dolo650", StockStatus.IN_STOCK, 500, 31.00, 5, true),
                "med_augmentin625" to PharmacyItemStock("med_augmentin625", StockStatus.IN_STOCK, 120, 185.00, 10, true),
                "med_azithral500" to PharmacyItemStock("med_azithral500", StockStatus.IN_STOCK, 250, 115.00, 15, true),
                "med_pan_d" to PharmacyItemStock("med_pan_d", StockStatus.IN_STOCK, 340, 145.00, 8, true),
                "med_glycomet_gp" to PharmacyItemStock("med_glycomet_gp", StockStatus.IN_STOCK, 400, 120.00, 12, true),
                "med_telma40" to PharmacyItemStock("med_telma40", StockStatus.IN_STOCK, 310, 95.00, 20, true),
                "med_montair_lc" to PharmacyItemStock("med_montair_lc", StockStatus.IN_STOCK, 280, 160.00, 25, true),
                "med_rybelsus" to PharmacyItemStock("med_rybelsus", StockStatus.LOW_STOCK, 6, 3150.00, 18, true),
                "med_budecort" to PharmacyItemStock("med_budecort", StockStatus.IN_STOCK, 150, 280.00, 10, true),
                "med_amoxicillin" to PharmacyItemStock("med_amoxicillin", StockStatus.IN_STOCK, 85, 90.00, 14, true),
                "med_atorvastatin" to PharmacyItemStock("med_atorvastatin", StockStatus.IN_STOCK, 200, 140.00, 30, true),
                "med_metformin" to PharmacyItemStock("med_metformin", StockStatus.IN_STOCK, 500, 45.00, 15, true),
                "med_albuterol" to PharmacyItemStock("med_albuterol", StockStatus.IN_STOCK, 180, 165.00, 10, true),
                "med_levothyroxine" to PharmacyItemStock("med_levothyroxine", StockStatus.IN_STOCK, 300, 135.00, 20, true)
            )
        ),
        // Bengaluru Pharmacies
        Pharmacy(
            id = "pharma_apollo_indiranagar",
            name = "Apollo Pharmacy 24/7 (Indiranagar)",
            chainType = "Apollo Pharmacy",
            address = "100 Feet Rd, Near CMH Signal, Indiranagar",
            city = "Bengaluru",
            state = "Karnataka",
            regionId = "region_bengaluru",
            pincode = "560038",
            phone = "+91 80 2521 4455",
            distanceKm = 0.8,
            latitude = 12.9784,
            longitude = 77.6408,
            hours = "Open 24/7",
            is24Hours = true,
            hasDriveThru = true,
            pharmacistBadge = true,
            confidenceScore = 99,
            inventory = mapOf(
                "med_dolo650" to PharmacyItemStock("med_dolo650", StockStatus.IN_STOCK, 85, 30.50, 5, true),
                "med_augmentin625" to PharmacyItemStock("med_augmentin625", StockStatus.IN_STOCK, 24, 182.00, 12, true),
                "med_azithral500" to PharmacyItemStock("med_azithral500", StockStatus.IN_STOCK, 40, 114.00, 15, true),
                "med_pan_d" to PharmacyItemStock("med_pan_d", StockStatus.IN_STOCK, 60, 142.00, 20, true),
                "med_glycomet_gp" to PharmacyItemStock("med_glycomet_gp", StockStatus.IN_STOCK, 55, 118.00, 25, true),
                "med_telma40" to PharmacyItemStock("med_telma40", StockStatus.IN_STOCK, 70, 92.00, 30, true),
                "med_montair_lc" to PharmacyItemStock("med_montair_lc", StockStatus.IN_STOCK, 45, 158.00, 18, true),
                "med_rybelsus" to PharmacyItemStock("med_rybelsus", StockStatus.OUT_OF_STOCK, 0, 3200.00, 10, true),
                "med_budecort" to PharmacyItemStock("med_budecort", StockStatus.LOW_STOCK, 3, 275.00, 8, true),
                "med_amoxicillin" to PharmacyItemStock("med_amoxicillin", StockStatus.IN_STOCK, 18, 92.00, 15, true),
                "med_atorvastatin" to PharmacyItemStock("med_atorvastatin", StockStatus.IN_STOCK, 90, 138.00, 40, true),
                "med_albuterol" to PharmacyItemStock("med_albuterol", StockStatus.LOW_STOCK, 4, 170.00, 22, true)
            )
        ),
        Pharmacy(
            id = "pharma_jan_aushadhi_jayanagar",
            name = "PM Jan Aushadhi Kendra (Affordable Generics)",
            chainType = "Jan Aushadhi",
            address = "4th T Block, Near Bus Stand, Jayanagar",
            city = "Bengaluru",
            state = "Karnataka",
            regionId = "region_bengaluru",
            pincode = "560041",
            phone = "+91 1800 180 8080",
            distanceKm = 1.6,
            latitude = 12.9298,
            longitude = 77.5838,
            hours = "9:00 AM - 9:30 PM",
            is24Hours = false,
            hasDriveThru = false,
            pharmacistBadge = true,
            confidenceScore = 98,
            inventory = mapOf(
                "med_dolo650" to PharmacyItemStock("med_dolo650", StockStatus.IN_STOCK, 150, 12.00, 10, true), // Highly subsidized
                "med_augmentin625" to PharmacyItemStock("med_augmentin625", StockStatus.IN_STOCK, 35, 75.00, 25, true),
                "med_azithral500" to PharmacyItemStock("med_azithral500", StockStatus.IN_STOCK, 50, 48.00, 30, true),
                "med_pan_d" to PharmacyItemStock("med_pan_d", StockStatus.IN_STOCK, 80, 38.00, 15, true),
                "med_glycomet_gp" to PharmacyItemStock("med_glycomet_gp", StockStatus.IN_STOCK, 120, 24.00, 20, true),
                "med_telma40" to PharmacyItemStock("med_telma40", StockStatus.IN_STOCK, 110, 18.00, 10, true),
                "med_montair_lc" to PharmacyItemStock("med_montair_lc", StockStatus.IN_STOCK, 65, 32.00, 12, true),
                "med_amoxicillin" to PharmacyItemStock("med_amoxicillin", StockStatus.IN_STOCK, 40, 28.00, 18, true),
                "med_atorvastatin" to PharmacyItemStock("med_atorvastatin", StockStatus.IN_STOCK, 95, 22.00, 22, true),
                "med_metformin" to PharmacyItemStock("med_metformin", StockStatus.IN_STOCK, 200, 11.00, 8, true),
                "med_levothyroxine" to PharmacyItemStock("med_levothyroxine", StockStatus.IN_STOCK, 90, 28.00, 14, true)
            )
        ),
        Pharmacy(
            id = "pharma_medplus_koramangala",
            name = "MedPlus Pharmacy (Koramangala 4th Block)",
            chainType = "MedPlus",
            address = "80 Feet Road, 4th Block, Koramangala",
            city = "Bengaluru",
            state = "Karnataka",
            regionId = "region_bengaluru",
            pincode = "560034",
            phone = "+91 80 2553 6677",
            distanceKm = 2.4,
            latitude = 12.9344,
            longitude = 77.6288,
            hours = "7:00 AM - 11:00 PM",
            is24Hours = false,
            hasDriveThru = false,
            pharmacistBadge = true,
            confidenceScore = 97,
            inventory = mapOf(
                "med_dolo650" to PharmacyItemStock("med_dolo650", StockStatus.IN_STOCK, 110, 30.00, 8, true),
                "med_augmentin625" to PharmacyItemStock("med_augmentin625", StockStatus.LOW_STOCK, 4, 184.00, 45, true),
                "med_azithral500" to PharmacyItemStock("med_azithral500", StockStatus.IN_STOCK, 30, 115.00, 15, true),
                "med_pan_d" to PharmacyItemStock("med_pan_d", StockStatus.IN_STOCK, 45, 144.00, 10, true),
                "med_glycomet_gp" to PharmacyItemStock("med_glycomet_gp", StockStatus.IN_STOCK, 75, 119.00, 18, true),
                "med_telma40" to PharmacyItemStock("med_telma40", StockStatus.IN_STOCK, 60, 94.00, 25, true),
                "med_rybelsus" to PharmacyItemStock("med_rybelsus", StockStatus.LOW_STOCK, 1, 3180.00, 5, true),
                "med_budecort" to PharmacyItemStock("med_budecort", StockStatus.IN_STOCK, 12, 280.00, 30, true)
            )
        ),
        Pharmacy(
            id = "pharma_manipal_hospital_hal",
            name = "Manipal Hospital 24/7 Central Pharmacy",
            chainType = "Hospital Pharmacy",
            address = "98 HAL Old Airport Road, Kodihalli",
            city = "Bengaluru",
            state = "Karnataka",
            regionId = "region_bengaluru",
            pincode = "560017",
            phone = "+91 80 2502 4444",
            distanceKm = 3.5,
            latitude = 12.9583,
            longitude = 77.6489,
            hours = "Open 24/7",
            is24Hours = true,
            hasDriveThru = false,
            pharmacistBadge = true,
            confidenceScore = 100,
            inventory = mapOf(
                "med_dolo650" to PharmacyItemStock("med_dolo650", StockStatus.IN_STOCK, 200, 31.00, 2, true),
                "med_augmentin625" to PharmacyItemStock("med_augmentin625", StockStatus.IN_STOCK, 80, 185.00, 5, true),
                "med_azithral500" to PharmacyItemStock("med_azithral500", StockStatus.IN_STOCK, 60, 115.00, 5, true),
                "med_rybelsus" to PharmacyItemStock("med_rybelsus", StockStatus.IN_STOCK, 8, 3190.00, 10, true),
                "med_budecort" to PharmacyItemStock("med_budecort", StockStatus.IN_STOCK, 30, 280.00, 8, true),
                "med_amoxicillin" to PharmacyItemStock("med_amoxicillin", StockStatus.IN_STOCK, 50, 90.00, 5, true),
                "med_albuterol" to PharmacyItemStock("med_albuterol", StockStatus.IN_STOCK, 40, 165.00, 5, true),
                "med_warfarin" to PharmacyItemStock("med_warfarin", StockStatus.IN_STOCK, 35, 85.00, 12, true)
            )
        ),
        // Delhi NCR Pharmacies
        Pharmacy(
            id = "pharma_apollo_cp_delhi",
            name = "Apollo Pharmacy 24/7 (Connaught Place)",
            chainType = "Apollo Pharmacy",
            address = "Block B, Inner Circle, Connaught Place",
            city = "Delhi NCR",
            state = "Delhi",
            regionId = "region_delhi_ncr",
            pincode = "110001",
            phone = "+91 11 2341 5566",
            distanceKm = 1.1,
            latitude = 28.6315,
            longitude = 77.2167,
            hours = "Open 24/7",
            is24Hours = true,
            hasDriveThru = true,
            pharmacistBadge = true,
            confidenceScore = 99,
            inventory = mapOf(
                "med_dolo650" to PharmacyItemStock("med_dolo650", StockStatus.IN_STOCK, 90, 31.00, 10, true),
                "med_augmentin625" to PharmacyItemStock("med_augmentin625", StockStatus.IN_STOCK, 28, 185.00, 15, true),
                "med_azithral500" to PharmacyItemStock("med_azithral500", StockStatus.IN_STOCK, 45, 115.00, 12, true),
                "med_pan_d" to PharmacyItemStock("med_pan_d", StockStatus.IN_STOCK, 75, 145.00, 20, true),
                "med_montair_lc" to PharmacyItemStock("med_montair_lc", StockStatus.IN_STOCK, 50, 160.00, 18, true),
                "med_budecort" to PharmacyItemStock("med_budecort", StockStatus.IN_STOCK, 22, 280.00, 8, true),
                "med_rybelsus" to PharmacyItemStock("med_rybelsus", StockStatus.OUT_OF_STOCK, 0, 3200.00, 45, false)
            )
        ),
        Pharmacy(
            id = "pharma_fortis_delhi",
            name = "Fortis Escorts Hospital Pharmacy 24/7",
            chainType = "Hospital Pharmacy",
            address = "Okhla Road, Sukhdev Vihar, New Delhi",
            city = "Delhi NCR",
            state = "Delhi",
            regionId = "region_delhi_ncr",
            pincode = "110025",
            phone = "+91 11 4713 5000",
            distanceKm = 3.8,
            latitude = 28.5604,
            longitude = 77.2797,
            hours = "Open 24/7",
            is24Hours = true,
            hasDriveThru = false,
            pharmacistBadge = true,
            confidenceScore = 100,
            inventory = mapOf(
                "med_dolo650" to PharmacyItemStock("med_dolo650", StockStatus.IN_STOCK, 180, 31.00, 5, true),
                "med_augmentin625" to PharmacyItemStock("med_augmentin625", StockStatus.IN_STOCK, 60, 185.00, 8, true),
                "med_rybelsus" to PharmacyItemStock("med_rybelsus", StockStatus.IN_STOCK, 5, 3180.00, 12, true),
                "med_budecort" to PharmacyItemStock("med_budecort", StockStatus.IN_STOCK, 35, 275.00, 5, true),
                "med_telma40" to PharmacyItemStock("med_telma40", StockStatus.IN_STOCK, 90, 95.00, 15, true)
            )
        ),
        // Mumbai Pharmacies
        Pharmacy(
            id = "pharma_wellness_forever_bandra",
            name = "Wellness Forever 24x7 Chemist (Bandra)",
            chainType = "Wellness Forever",
            address = "Hill Road, Opp. St. Joseph's, Bandra West",
            city = "Mumbai",
            state = "Maharashtra",
            regionId = "region_mumbai",
            pincode = "400050",
            phone = "+91 22 2640 1234",
            distanceKm = 1.2,
            latitude = 19.0544,
            longitude = 72.8402,
            hours = "Open 24/7",
            is24Hours = true,
            hasDriveThru = true,
            pharmacistBadge = true,
            confidenceScore = 99,
            inventory = mapOf(
                "med_dolo650" to PharmacyItemStock("med_dolo650", StockStatus.IN_STOCK, 120, 31.00, 6, true),
                "med_augmentin625" to PharmacyItemStock("med_augmentin625", StockStatus.LOW_STOCK, 3, 185.00, 30, true),
                "med_azithral500" to PharmacyItemStock("med_azithral500", StockStatus.IN_STOCK, 55, 115.00, 10, true),
                "med_pan_d" to PharmacyItemStock("med_pan_d", StockStatus.IN_STOCK, 65, 145.00, 15, true),
                "med_glycomet_gp" to PharmacyItemStock("med_glycomet_gp", StockStatus.IN_STOCK, 80, 120.00, 20, true),
                "med_montair_lc" to PharmacyItemStock("med_montair_lc", StockStatus.IN_STOCK, 40, 160.00, 12, true),
                "med_rybelsus" to PharmacyItemStock("med_rybelsus", StockStatus.LOW_STOCK, 2, 3190.00, 8, true),
                "med_budecort" to PharmacyItemStock("med_budecort", StockStatus.IN_STOCK, 18, 280.00, 14, true)
            )
        ),
        // Hyderabad Pharmacies
        Pharmacy(
            id = "pharma_medplus_banjara_hyd",
            name = "MedPlus 24/7 (Banjara Hills)",
            chainType = "MedPlus",
            address = "Road No. 12, Banjara Hills, Near Cancer Hospital",
            city = "Hyderabad",
            state = "Telangana",
            regionId = "region_hyderabad",
            pincode = "500034",
            phone = "+91 40 2333 4455",
            distanceKm = 1.5,
            latitude = 17.4156,
            longitude = 78.4357,
            hours = "Open 24/7",
            is24Hours = true,
            hasDriveThru = true,
            pharmacistBadge = true,
            confidenceScore = 98,
            inventory = mapOf(
                "med_dolo650" to PharmacyItemStock("med_dolo650", StockStatus.IN_STOCK, 95, 30.50, 8, true),
                "med_augmentin625" to PharmacyItemStock("med_augmentin625", StockStatus.IN_STOCK, 30, 184.00, 15, true),
                "med_azithral500" to PharmacyItemStock("med_azithral500", StockStatus.IN_STOCK, 40, 114.00, 20, true),
                "med_pan_d" to PharmacyItemStock("med_pan_d", StockStatus.IN_STOCK, 55, 142.00, 12, true),
                "med_telma40" to PharmacyItemStock("med_telma40", StockStatus.IN_STOCK, 65, 92.00, 18, true),
                "med_rybelsus" to PharmacyItemStock("med_rybelsus", StockStatus.OUT_OF_STOCK, 0, 3200.00, 60, false)
            )
        ),
        // Chennai Pharmacies
        Pharmacy(
            id = "pharma_apollo_anna_nagar_chennai",
            name = "Apollo Pharmacy 24/7 (Anna Nagar)",
            chainType = "Apollo Pharmacy",
            address = "2nd Avenue, Near Roundtana, Anna Nagar",
            city = "Chennai",
            state = "Tamil Nadu",
            regionId = "region_chennai",
            pincode = "600040",
            phone = "+91 44 2626 3344",
            distanceKm = 1.0,
            latitude = 13.0850,
            longitude = 80.2101,
            hours = "Open 24/7",
            is24Hours = true,
            hasDriveThru = true,
            pharmacistBadge = true,
            confidenceScore = 99,
            inventory = mapOf(
                "med_dolo650" to PharmacyItemStock("med_dolo650", StockStatus.IN_STOCK, 100, 30.50, 5, true),
                "med_augmentin625" to PharmacyItemStock("med_augmentin625", StockStatus.IN_STOCK, 25, 185.00, 10, true),
                "med_azithral500" to PharmacyItemStock("med_azithral500", StockStatus.IN_STOCK, 35, 115.00, 15, true),
                "med_pan_d" to PharmacyItemStock("med_pan_d", StockStatus.IN_STOCK, 60, 144.00, 12, true),
                "med_glycomet_gp" to PharmacyItemStock("med_glycomet_gp", StockStatus.IN_STOCK, 70, 119.00, 18, true),
                "med_telma40" to PharmacyItemStock("med_telma40", StockStatus.IN_STOCK, 80, 93.00, 22, true)
            )
        ),
        // Kolkata Pharmacies
        Pharmacy(
            id = "pharma_frank_ross_kolkata",
            name = "Frank Ross Pharmacy (Park Street)",
            chainType = "Netmeds / Frank Ross",
            address = "Park Street, Near Flurys, Central Kolkata",
            city = "Kolkata",
            state = "West Bengal",
            regionId = "region_kolkata",
            pincode = "700016",
            phone = "+91 33 2229 7890",
            distanceKm = 1.8,
            latitude = 22.5535,
            longitude = 88.3524,
            hours = "8:00 AM - 10:30 PM",
            is24Hours = false,
            hasDriveThru = false,
            pharmacistBadge = true,
            confidenceScore = 96,
            inventory = mapOf(
                "med_dolo650" to PharmacyItemStock("med_dolo650", StockStatus.IN_STOCK, 80, 31.00, 12, true),
                "med_augmentin625" to PharmacyItemStock("med_augmentin625", StockStatus.LOW_STOCK, 2, 185.00, 40, true),
                "med_azithral500" to PharmacyItemStock("med_azithral500", StockStatus.IN_STOCK, 25, 115.00, 20, true),
                "med_pan_d" to PharmacyItemStock("med_pan_d", StockStatus.IN_STOCK, 45, 145.00, 18, true),
                "med_montair_lc" to PharmacyItemStock("med_montair_lc", StockStatus.IN_STOCK, 30, 160.00, 25, true)
            )
        ),
        // Pune Pharmacies
        Pharmacy(
            id = "pharma_sri_balaji_pune",
            name = "Sri Balaji Medicals (Independent Chemist)",
            chainType = "Independent",
            address = "Fergusson College Road, Shivajinagar",
            city = "Pune",
            state = "Maharashtra",
            regionId = "region_pune",
            pincode = "411004",
            phone = "+91 20 2565 1122",
            distanceKm = 0.9,
            latitude = 18.5284,
            longitude = 73.8422,
            hours = "8:30 AM - 11:00 PM",
            is24Hours = false,
            hasDriveThru = false,
            pharmacistBadge = true,
            confidenceScore = 95,
            inventory = mapOf(
                "med_dolo650" to PharmacyItemStock("med_dolo650", StockStatus.IN_STOCK, 90, 30.00, 8, true),
                "med_augmentin625" to PharmacyItemStock("med_augmentin625", StockStatus.IN_STOCK, 18, 182.00, 15, true),
                "med_azithral500" to PharmacyItemStock("med_azithral500", StockStatus.IN_STOCK, 30, 112.00, 18, true),
                "med_pan_d" to PharmacyItemStock("med_pan_d", StockStatus.IN_STOCK, 50, 140.00, 12, true),
                "med_glycomet_gp" to PharmacyItemStock("med_glycomet_gp", StockStatus.IN_STOCK, 60, 118.00, 20, true),
                "med_telma40" to PharmacyItemStock("med_telma40", StockStatus.IN_STOCK, 75, 90.00, 25, true)
            )
        )
    )

    val precomputedInteractions: List<DrugInteractionResult> = listOf(
        DrugInteractionResult(
            drugA = "Warfarin Sodium",
            drugB = "Ibuprofen",
            severity = InteractionSeverity.MAJOR,
            summary = "Substantially elevated severe gastrointestinal hemorrhage and prolonged bleeding risk.",
            clinicalMechanism = "Ibuprofen inhibits COX-1 platelet aggregation and causes gastric mucosa irritation, while Warfarin impedes prothrombin synthesis. Additive synergistic antihemostatic effect.",
            recommendedAction = "Avoid concurrent use. Use Acetaminophen (Paracetamol) for analgesia with INR monitoring, or consult prescribing hematologist.",
            monitoringNotes = "Watch for melena (dark stools), hematuria, unexplained hematomas, or dizziness.",
            foodAlcoholWarning = "Avoid alcohol which further increases GI mucosal ulceration."
        ),
        DrugInteractionResult(
            drugA = "Lisinopril",
            drugB = "Ibuprofen",
            severity = InteractionSeverity.MODERATE,
            summary = "Reduced antihypertensive efficacy and increased risk of acute kidney injury / hyperkalemia.",
            clinicalMechanism = "NSAIDs inhibit renal vasodilatory prostaglandins (PGE2, PGI2), inducing fluid retention and counteracting ACE-inhibitor-induced vasodilation.",
            recommendedAction = "Limit chronic NSAID duration to under 5 days. Monitor blood pressure and serum creatinine/eGFR.",
            monitoringNotes = "Check BUN/creatinine and potassium levels if used for more than 48 hours."
        ),
        DrugInteractionResult(
            drugA = "Sertraline HCl",
            drugB = "Ibuprofen",
            severity = InteractionSeverity.MODERATE,
            summary = "Increased upper gastrointestinal bleeding risk.",
            clinicalMechanism = "SSRIs deplete platelet serotonin stores essential for normal aggregation, compounding NSAID-induced gastric ulceration.",
            recommendedAction = "Consider gastroprotective co-prescription (e.g. Omeprazole/PPI) if both must be used concurrently.",
            monitoringNotes = "Report symptoms of dyspepsia, epigastric burning, or dark stools."
        ),
        DrugInteractionResult(
            drugA = "Atorvastatin",
            drugB = "Azithromycin",
            severity = InteractionSeverity.MINOR,
            summary = "Mild potential elevation of statin plasma concentration.",
            clinicalMechanism = "Macrolides are mild-to-moderate CYP3A4 inhibitors, potentially reducing Atorvastatin hepatic clearance.",
            recommendedAction = "Short-course antibiotic is usually acceptable; monitor for unusual muscle soreness or weakness (myalgia).",
            monitoringNotes = "Advise patient to report unexplained muscle pain or brown urine immediately."
        ),
        DrugInteractionResult(
            drugA = "Metformin HCl",
            drugB = "Prednisone",
            severity = InteractionSeverity.MODERATE,
            summary = "Antagonism of glycemic control leading to hyperglycemia.",
            clinicalMechanism = "Corticosteroids stimulate hepatic gluconeogenesis and induce peripheral insulin resistance, counteracting Metformin's hypoglycemic effect.",
            recommendedAction = "Increase self-monitoring of blood glucose (SMBG). Metformin dose adjustment or temporary insulin therapy may be needed.",
            monitoringNotes = "Check fasting and postprandial glucose levels frequently during steroid taper."
        ),
        DrugInteractionResult(
            drugA = "Lisinopril",
            drugB = "Warfarin Sodium",
            severity = InteractionSeverity.SAFE,
            summary = "No clinically significant pharmacokinetic or pharmacodynamic interaction.",
            clinicalMechanism = "Metabolized through distinct non-interfering physiological pathways.",
            recommendedAction = "Safe to co-administer as directed.",
            monitoringNotes = "Routine blood pressure and INR monitoring as individually indicated."
        ),
        DrugInteractionResult(
            drugA = "Omeprazole",
            drugB = "Levothyroxine Sodium",
            severity = InteractionSeverity.MODERATE,
            summary = "Decreased absorption and reduced efficacy of thyroid hormone replacement.",
            clinicalMechanism = "Omeprazole increases gastric pH, impairing the dissolution and intestinal absorption of Levothyroxine.",
            recommendedAction = "Separate administration times: take Levothyroxine on an empty stomach at least 4 hours before Omeprazole, or monitor TSH levels.",
            monitoringNotes = "Recheck serum TSH after 6–8 weeks if PPI is initiated or discontinued."
        )
    )

    val shortageAlerts: List<ShortageAlertItem> = listOf(
        ShortageAlertItem(
            id = "alert_amox_pediatric",
            medicationName = "Amoxicillin Oral Suspension & 500mg Caps",
            classCategory = "Beta-Lactam Antibiotics",
            severity = ShortageLevel.CRITICAL_STOCKOUT,
            reason = "Global active pharmaceutical ingredient (API) supply constraint combined with seasonal pediatric respiratory surge.",
            affectedRegions = listOf("North America", "European Union", "India Metro Hubs"),
            estResolution = "Q4 2026",
            safeTherapeuticAlternatives = listOf("Cefdinir 125mg/5mL", "Azithromycin 200mg/5mL", "Cephalexin suspension", "Amoxicillin-Clavulanate (Augmentin)")
        ),
        ShortageAlertItem(
            id = "alert_glp1_semaglutide",
            medicationName = "Semaglutide (Ozempic / Wegovy)",
            classCategory = "GLP-1 Receptor Agonists",
            severity = ShortageLevel.CRITICAL_STOCKOUT,
            reason = "Exponential off-label demand for weight management surpassing global auto-injector device manufacturing capacity.",
            affectedRegions = listOf("United States", "United Kingdom", "Australia", "Middle East"),
            estResolution = "Ongoing Allocation Restraints",
            safeTherapeuticAlternatives = listOf("Tirzepatide (Mounjaro)", "Dulaglutide (Trulicity)", "Oral Rybelsus", "Metformin + SGLT2i")
        ),
        ShortageAlertItem(
            id = "alert_adhd_stimulants",
            medicationName = "Dextroamphetamine-Amphetamine (Adderall)",
            classCategory = "CNS Schedule II Stimulants",
            severity = ShortageLevel.CRITICAL_STOCKOUT,
            reason = "Regulatory quota caps on raw active precursor production and surging telehealth diagnostic rates.",
            affectedRegions = listOf("United States", "Canada"),
            estResolution = "Rolling Regional Allocation",
            safeTherapeuticAlternatives = listOf("Methylphenidate ER (Concerta)", "Lisdexamfetamine (Vyvanse)", "Atomoxetine", "Guanfacine ER")
        ),
        ShortageAlertItem(
            id = "alert_albuterol_inhalers",
            medicationName = "Albuterol / Salbutamol HFA Inhalers",
            classCategory = "Respiratory Bronchodilators",
            severity = ShortageLevel.MODERATE_SHORTAGE,
            reason = "Propellant reformulation transitions and closure of primary contract packaging facility.",
            affectedRegions = listOf("Midwest & West Coast US", "UK NHS Trusts"),
            estResolution = "Q3 2026",
            safeTherapeuticAlternatives = listOf("Levalbuterol (Xopenex) HFA", "Ipratropium-Albuterol (Combivent)", "Oral Terbutaline")
        )
    )

    val sampleCrowdReports: List<CrowdStockReport> = listOf(
        CrowdStockReport(
            id = 1,
            medicationName = "Amoxicillin 500mg",
            pharmacyId = "pharma_apex",
            pharmacyName = "Apex Care Community Pharmacy",
            status = StockStatus.IN_STOCK,
            notes = "Pharmacist confirmed fresh delivery of 14 boxes of 500mg capsules this morning. Oral liquid suspension still low.",
            reporterType = "Verified Pharmacist",
            timestamp = System.currentTimeMillis() - 1000 * 60 * 25,
            upvotes = 18,
            downvotes = 0,
            priceReported = 18.50
        ),
        CrowdStockReport(
            id = 2,
            medicationName = "Semaglutide 1mg Pen",
            pharmacyId = "pharma_cvs_downtown",
            pharmacyName = "CVS Pharmacy #4182",
            status = StockStatus.OUT_OF_STOCK,
            notes = "Checked at the counter at 2pm. No 0.5mg or 1mg pens in stock. Pharmacist said next shipment is delayed to next Tuesday.",
            reporterType = "Community Shopper",
            timestamp = System.currentTimeMillis() - 1000 * 60 * 90,
            upvotes = 12,
            downvotes = 1,
            priceReported = 0.0
        ),
        CrowdStockReport(
            id = 3,
            medicationName = "Adderall XR 20mg",
            pharmacyId = "pharma_memorial_hospital",
            pharmacyName = "Memorial University Outpatient Pharmacy",
            status = StockStatus.IN_STOCK,
            notes = "Hospital outpatient dispensary has brand & generic 20mg XR available with valid physical/e-script.",
            reporterType = "Prescription Patient",
            timestamp = System.currentTimeMillis() - 1000 * 60 * 45,
            upvotes = 24,
            downvotes = 0,
            priceReported = 42.00
        )
    )

    val samplePrescriptions: List<PrescriptionEntity> = listOf(
        PrescriptionEntity(
            id = 1,
            medicationName = "Lisinopril",
            dosage = "20mg Tablet",
            frequency = "Once daily in the morning",
            prescriber = "Dr. Sarah Chen, MD (Cardiology)",
            refillDate = "In 12 days (Sep 12)",
            pillsRemaining = 24,
            notes = "For blood pressure control. Take with water."
        ),
        PrescriptionEntity(
            id = 2,
            medicationName = "Atorvastatin",
            dosage = "20mg Tablet",
            frequency = "Once daily at bedtime",
            prescriber = "Dr. Sarah Chen, MD (Cardiology)",
            refillDate = "In 18 days (Sep 18)",
            pillsRemaining = 18,
            notes = "Cholesterol management. Avoid excessive grapefruit juice."
        ),
        PrescriptionEntity(
            id = 3,
            medicationName = "Metformin HCl",
            dosage = "500mg ER Tablet",
            frequency = "Twice daily with meals",
            prescriber = "Dr. Michael Ross, MD (Endocrinology)",
            refillDate = "In 5 days (Sep 5) - Refill Soon!",
            pillsRemaining = 8,
            notes = "Take with breakfast and dinner."
        )
    )
}
