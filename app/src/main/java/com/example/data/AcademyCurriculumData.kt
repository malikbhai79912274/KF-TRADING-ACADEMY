package com.example.data

import com.example.model.CandleData
import com.example.model.CourseModule
import com.example.model.LessonItem
import com.example.model.LessonSection
import com.example.model.PatternCard
import com.example.model.PatternCategory
import com.example.model.SignalBias
import com.example.model.SkillLevel

object AcademyCurriculumData {

    val modules: List<CourseModule> = listOf(
        CourseModule(
            id = "mod_basics",
            title = "1. Stock Market & Trading Basics",
            subtitle = "Market kaise kaam karta hai, Intraday vs Swing & Order types",
            level = SkillLevel.BEGINNER,
            badge = "Foundation",
            lessons = listOf(
                LessonItem(
                    id = "l_market_intro",
                    moduleId = "mod_basics",
                    title = "Trading kya hai? Intraday vs Swing",
                    subtitle = "Apne time aur capital ke hisaab se sahi style chuno",
                    level = SkillLevel.BEGINNER,
                    durationMinutes = 4,
                    sections = listOf(
                        LessonSection(
                            heading = "Trading aur Investing mein farq",
                            body = "Investing mein aap acchi companies ke shares saalon ke liye hold karte ho. Trading mein aap short-term price movement (minutes, ghante, ya kuch din) se profit nikalte ho. Yahan timing, chart reading aur discipline sabse zyada matter karta hai."
                        ),
                        LessonSection(
                            heading = "Intraday vs Swing Trading",
                            body = "Intraday mein trade subah 9:15 se 3:15 ke beech hi open aur close hota hai — overnight gap risk nahi hota, par screen time zyada lagta hai. Swing trading mein aap 2 din se 3 hafte tak position hold karte ho — job ya college ke saath ye sabse practical mode hai."
                        ),
                        LessonSection(
                            heading = "Order Types jo har trader ko aane chahiye",
                            body = "1) Market Order: Turant current price pe buy/sell.\n2) Limit Order: Apne fixed price par order lagana (behtar entry ke liye).\n3) Stop-Loss (SL) Order: Loss ko ek fixed limit par rokne ka safety belt."
                        )
                    ),
                    keyTakeaways = listOf(
                        "Beginners ke liye Swing Trading ya Cash Equity se start karna sabse safe hai.",
                        "Bina Stop-Loss ke kabhi bhi Intraday trade mat lo.",
                        "Limit Order slippage bachata hai aur discipline banata hai."
                    ),
                    proTip = "Pehle 60 din sirf 1-2 stocks ya Nifty index ko observe karo — 50 charts ek saath dekhne se confusion badhta hai.",
                    previewCandles = listOf(
                        CandleData(0.20f, 0.35f, 0.16f, 0.32f),
                        CandleData(0.32f, 0.42f, 0.28f, 0.38f),
                        CandleData(0.38f, 0.44f, 0.30f, 0.34f),
                        CandleData(0.34f, 0.58f, 0.33f, 0.55f),
                        CandleData(0.55f, 0.72f, 0.51f, 0.68f),
                        CandleData(0.68f, 0.80f, 0.63f, 0.76f)
                    ),
                    supportLevel = 0.30f,
                    resistanceLevel = 0.78f
                ),
                LessonItem(
                    id = "l_candles_anatomy",
                    moduleId = "mod_basics",
                    title = "Candlestick ki Anatomy (OHLC)",
                    subtitle = "Open, High, Low, Close aur Wick ki kahani",
                    level = SkillLevel.BEGINNER,
                    durationMinutes = 5,
                    sections = listOf(
                        LessonSection(
                            heading = "Ek Candle kya batati hai?",
                            body = "Har candle 4 numbers dikhati hai: Open, High, Low, Close. Agar Close price Open se upar hai toh Green (Bullish) candle banti hai — matlab buyers jeet gaye. Agar Close niche hai toh Red (Bearish) candle — matlab sellers heavy rahe."
                        ),
                        LessonSection(
                            heading = "Body vs Wick (Shadow)",
                            body = "Candle ka mota hissa 'Body' hota hai jo real momentum dikhata hai. Patli lines upar aur niche 'Wick' ya 'Shadow' hoti hain — ye rejection dikhati hain. Lambi lower wick ka matlab hai niche se buyers ne price ko upar dhakel diya!"
                        )
                    ),
                    keyTakeaways = listOf(
                        "Badi body = strong buyers ya sellers ka control.",
                        "Lambi lower wick support par buying pressure dikhati hai.",
                        "Lambi upper wick resistance par selling rejection dikhati hai."
                    ),
                    proTip = "Single candle hamesha level ke saath dekho. Support par bani lambi lower wick wali candle gold setup hoti hai!",
                    previewCandles = listOf(
                        CandleData(0.62f, 0.65f, 0.48f, 0.50f),
                        CandleData(0.50f, 0.54f, 0.35f, 0.38f),
                        CandleData(0.38f, 0.43f, 0.20f, 0.41f),
                        CandleData(0.41f, 0.62f, 0.40f, 0.59f),
                        CandleData(0.59f, 0.76f, 0.56f, 0.73f)
                    ),
                    supportLevel = 0.22f
                )
            )
        ),
        CourseModule(
            id = "mod_price_action",
            title = "2. Price Action & Chart Structure",
            subtitle = "Support, Resistance, Trendlines aur Breakout vs Fakeout",
            level = SkillLevel.BEGINNER,
            badge = "Core Skill",
            lessons = listOf(
                LessonItem(
                    id = "l_sr_zones",
                    moduleId = "mod_price_action",
                    title = "Support & Resistance Zones Draw Karna",
                    subtitle = "Exact lines nahi, demand aur supply zones pehchano",
                    level = SkillLevel.BEGINNER,
                    durationMinutes = 6,
                    sections = listOf(
                        LessonSection(
                            heading = "Support aur Resistance kya hote hain?",
                            body = "Support ek floor (zameen) jaisa hai jahan buyers active ho jaate hain aur price ruk kar bounce karta hai. Resistance ek ceiling (chhat) jaisi hai jahan sellers profit booking ya shorting karte hain."
                        ),
                        LessonSection(
                            heading = "Role Reversal Rule (S/R Flip)",
                            body = "Jab strong resistance upar toot-ta hai, toh wahi level baad mein Support ban jaata hai. Pro traders breakout ke baad jab price us level ko retest karne aata hai tab high-probability entry lete hain."
                        )
                    ),
                    keyTakeaways = listOf(
                        "S/R hamesha ek zone (area) hota hai, single patli line nahi.",
                        "Jitni baar level test hoga, wo utna weak hota jaata hai.",
                        "Breakout + Retest sabse clean aur safe entry deta hai."
                    ),
                    proTip = "Pehle Daily ya 1-Hour timeframe par major zones mark karo, phir 15-min ya 5-min par entry dhoondo.",
                    previewCandles = listOf(
                        CandleData(0.30f, 0.52f, 0.28f, 0.50f),
                        CandleData(0.50f, 0.55f, 0.35f, 0.38f),
                        CandleData(0.38f, 0.56f, 0.36f, 0.54f),
                        CandleData(0.54f, 0.72f, 0.52f, 0.69f),
                        CandleData(0.69f, 0.71f, 0.53f, 0.57f),
                        CandleData(0.57f, 0.85f, 0.56f, 0.83f)
                    ),
                    supportLevel = 0.30f,
                    resistanceLevel = 0.55f
                ),
                LessonItem(
                    id = "l_fakeout",
                    moduleId = "mod_price_action",
                    title = "Breakout vs Fakeout (Trap) Se Kaise Bachein",
                    subtitle = "Retail traps ko pehchanne ka Pro tareeqa",
                    level = SkillLevel.PRO,
                    durationMinutes = 6,
                    sections = listOf(
                        LessonSection(
                            heading = "Fakeout kyun hota hai?",
                            body = "Bade institutions ko apni badi quantity fill karne ke liye liquidity chahiye hoti hai. Wo resistance ke thoda upar price push karte hain jahan retail traders buy breakout aur short sellers ke stop-loss lage hote hain — aur phir market reverse ho jaata hai."
                        ),
                        LessonSection(
                            heading = "Real Breakout ke 3 Filters",
                            body = "1) Candle Closing: Resistance ke upar strong full-body candle close honi chahiye, sirf wick nahi.\n2) Volume Spike: Breakout candle mein average se 1.5x+ volume hona chahiye.\n3) Consolidation: Breakout se pehle agar price resistance ke paas tight range banaye toh breakout zyada tikta hai."
                        )
                    ),
                    keyTakeaways = listOf(
                        "Chalti candle mein FOMO buy mat karo — candle close hone ka wait karo.",
                        "Bina volume ke breakout aksar trap hota hai.",
                        "Failed breakout (trap) opposite direction mein bahut tez move deta hai."
                    ),
                    proTip = "Agar breakout candle mein 50% se badi upper wick hai, toh wo buyers ka trap ho sakta hai — wait karo!",
                    previewCandles = listOf(
                        CandleData(0.45f, 0.60f, 0.42f, 0.58f),
                        CandleData(0.58f, 0.62f, 0.50f, 0.53f),
                        CandleData(0.53f, 0.78f, 0.52f, 0.56f),
                        CandleData(0.56f, 0.58f, 0.36f, 0.38f),
                        CandleData(0.38f, 0.42f, 0.22f, 0.24f)
                    ),
                    resistanceLevel = 0.62f
                )
            )
        ),
        CourseModule(
            id = "mod_indicators",
            title = "3. Indicators, EMA & Volume Secrets",
            subtitle = "RSI Divergence, 9/21 EMA Pullback aur VWAP institutional flow",
            level = SkillLevel.PRO,
            badge = "Pro Strategy",
            lessons = listOf(
                LessonItem(
                    id = "l_ema_vwap",
                    moduleId = "mod_indicators",
                    title = "EMA 9/21 aur VWAP Strategy",
                    subtitle = "Trend ke saath high-accuracy pullback entries",
                    level = SkillLevel.PRO,
                    durationMinutes = 7,
                    sections = listOf(
                        LessonSection(
                            heading = "Moving Averages (EMA) ka sahi use",
                            body = "9 EMA aur 21 EMA dynamic support/resistance ka kaam karte hain. Jab price dono EMAs ke upar ho aur 9 EMA, 21 EMA ke upar ho, tab uptrend strong hota hai. Chalte move ke piche bhagne ke bajaye jab price 9 ya 21 EMA par pullback le kar green candle banaye tab entry lo."
                        ),
                        LessonSection(
                            heading = "VWAP: Intraday Institutional Benchmark",
                            body = "VWAP (Volume Weighted Average Price) batata hai ki pure din ka volume-adjusted average price kya hai. Price agar VWAP ke upar hold kar raha hai toh buyers control mein hain; VWAP ke niche sellers dominate karte hain."
                        )
                    ),
                    keyTakeaways = listOf(
                        "Indicators lagging hote hain — inhe hamesha Price Action ke saath combine karo.",
                        "Sideways market mein EMA crossovers false signals dete hain.",
                        "VWAP + Price Action intraday traders ka best combo hai."
                    ),
                    proTip = "Trend day mein 21 EMA par pehla pullback sabse high Risk:Reward trade deta hai.",
                    previewCandles = listOf(
                        CandleData(0.25f, 0.42f, 0.24f, 0.40f),
                        CandleData(0.40f, 0.58f, 0.38f, 0.55f),
                        CandleData(0.55f, 0.57f, 0.44f, 0.46f),
                        CandleData(0.46f, 0.64f, 0.45f, 0.62f),
                        CandleData(0.62f, 0.79f, 0.60f, 0.77f)
                    )
                ),
                LessonItem(
                    id = "l_rsi_div",
                    moduleId = "mod_indicators",
                    title = "RSI Divergence: Trend Reversal Pehle Pakdo",
                    subtitle = "Overbought/Oversold se aage badh kar smart divergence padho",
                    level = SkillLevel.PRO,
                    durationMinutes = 6,
                    sections = listOf(
                        LessonSection(
                            heading = "Sirf 70/30 dekhna galti kyun hai?",
                            body = "Strong uptrend mein RSI 70 ke upar kai din reh sakta hai, iska matlab ye nahi ki turant sell kar do! Asli magic 'Divergence' mein hai."
                        ),
                        LessonSection(
                            heading = "Bullish & Bearish Divergence",
                            body = "Bullish Divergence: Jab price naya Lower Low banaye lekin RSI Higher Low banaye — matlab selling momentum kamzor ho raha hai. Bearish Divergence: Jab price Higher High banaye par RSI Lower High banaye — matlab rally thak rahi hai."
                        )
                    ),
                    keyTakeaways = listOf(
                        "RSI 70/30 par blind reversal mat lo.",
                        "Key Support par Bullish Divergence high-probability bounce signal hai.",
                        "Confirmation ke liye candle close ka wait zaroor karo."
                    ),
                    proTip = "Divergence + Key Support/Resistance + Engulfing candle = A+ Sniper Setup.",
                    previewCandles = listOf(
                        CandleData(0.68f, 0.70f, 0.46f, 0.48f),
                        CandleData(0.48f, 0.58f, 0.45f, 0.54f),
                        CandleData(0.54f, 0.56f, 0.32f, 0.36f),
                        CandleData(0.36f, 0.60f, 0.35f, 0.58f),
                        CandleData(0.58f, 0.76f, 0.56f, 0.74f)
                    ),
                    supportLevel = 0.33f
                )
            )
        ),
        CourseModule(
            id = "mod_risk",
            title = "4. Risk Management & Psychology",
            subtitle = "Capital bachao, 1:2+ R:R aur FOMO/Revenge Trading control",
            level = SkillLevel.BOTH,
            badge = "Most Important",
            lessons = listOf(
                LessonItem(
                    id = "l_risk_1pct",
                    moduleId = "mod_risk",
                    title = "1% Risk Rule & Position Sizing Formula",
                    subtitle = "10 lagatar losses ke baad bhi account zinda kaise rakhein",
                    level = SkillLevel.BEGINNER,
                    durationMinutes = 5,
                    sections = listOf(
                        LessonSection(
                            heading = "Account Zero hone se kaise bachayein?",
                            body = "Professional traders ek trade mein apne total capital ka sirf 1% se 2% risk karte hain. Agar aapka capital ₹1,00,000 hai, toh ek trade mein max loss ₹1,000 se ₹2,000 ke beech hona chahiye."
                        ),
                        LessonSection(
                            heading = "Position Size Formula",
                            body = "Quantity = Max Risk (₹) ÷ (Entry Price - Stop Loss Price).\nExample: Capital ₹50,000, Risk 1% = ₹500. Agar Entry ₹200 aur SL ₹190 hai (Risk/share = ₹10), toh Quantity = 500 ÷ 10 = 50 shares."
                        )
                    ),
                    keyTakeaways = listOf(
                        "Har trade se pehle apna max loss ₹ mein fix karo.",
                        "Risk-Reward minimum 1:2 rakho — isse 40% win-rate par bhi profit hota hai.",
                        "Is app ke Tools tab mein built-in Position Size Calculator use karo."
                    ),
                    proTip = "Capital aapki oxygen hai. Profit market deta hai, lekin loss control sirf aapke haath mein hai.",
                    previewCandles = listOf(
                        CandleData(0.35f, 0.45f, 0.32f, 0.42f),
                        CandleData(0.42f, 0.50f, 0.39f, 0.47f),
                        CandleData(0.47f, 0.65f, 0.45f, 0.62f),
                        CandleData(0.62f, 0.80f, 0.60f, 0.78f)
                    )
                ),
                LessonItem(
                    id = "l_psychology",
                    moduleId = "mod_risk",
                    title = "FOMO, Greed & Revenge Trading Control",
                    subtitle = "Pro trader mindset: Process > Single trade outcome",
                    level = SkillLevel.PRO,
                    durationMinutes = 5,
                    sections = listOf(
                        LessonSection(
                            heading = "Revenge Trading ka khatra",
                            body = "Ek stop-loss hit hone ke baad gussa ya frustration mein turant bada lot size le kar loss recover karne ki koshish karna 'Revenge Trading' hai. 90% accounts isi ek galti se washout hote hain."
                        ),
                        LessonSection(
                            heading = "Daily Max Loss & 2-Loss Rule",
                            body = "Agar ek din mein lagatar 2 trades SL hit kar dein, toh terminal band kar do aur walk par chale jao. Market kal bhi khulega, aapka capital bacha rehna chahiye."
                        )
                    ),
                    keyTakeaways = listOf(
                        "Ek missed trade se kuch nahi jaata — FOMO mein galat entry mat lo.",
                        "2 lagatar losses ke baad trading pause karna Pro habit hai.",
                        "Har trade ka screenshot aur reason note karo taaki galtiyan repeat na hon."
                    ),
                    proTip = "Acha trade wahi hai jo aapke rules ke hisaab se liya gaya ho — chahe usme SL hit ho ya Target!",
                    previewCandles = listOf(
                        CandleData(0.70f, 0.72f, 0.55f, 0.58f),
                        CandleData(0.58f, 0.60f, 0.44f, 0.46f),
                        CandleData(0.46f, 0.52f, 0.42f, 0.50f),
                        CandleData(0.50f, 0.66f, 0.49f, 0.64f),
                        CandleData(0.64f, 0.80f, 0.62f, 0.78f)
                    )
                )
            )
        )
    )

    val patterns: List<PatternCard> = listOf(
        PatternCard(
            id = "p_hammer",
            name = "Hammer",
            hinglishTitle = "Bullish Hammer (Support Bounce)",
            category = PatternCategory.CANDLESTICK,
            bias = SignalBias.BULLISH,
            level = SkillLevel.BEGINNER,
            candles = listOf(
                CandleData(0.75f, 0.78f, 0.56f, 0.58f),
                CandleData(0.58f, 0.60f, 0.42f, 0.45f),
                CandleData(0.44f, 0.48f, 0.18f, 0.46f),
                CandleData(0.46f, 0.68f, 0.45f, 0.65f)
            ),
            supportLine = 0.20f,
            psychology = "Sellers ne price ko kaafi niche dhakela, par support par strong buyers ne wapas open ke paas close kar diya. Chhoti body aur 2x+ lambi lower wick.",
            entryRule = "Hammer ke High ke upar agli green candle break ya close kare tab BUY.",
            stopLossRule = "Hammer ke Low ke thoda niche SL rakhein.",
            mistakeToAvoid = "Downtrend ya support ke bina beech chart mein Hammer par trade mat lo."
        ),
        PatternCard(
            id = "p_shooting_star",
            name = "Shooting Star",
            hinglishTitle = "Shooting Star (Resistance Rejection)",
            category = PatternCategory.CANDLESTICK,
            bias = SignalBias.BEARISH,
            level = SkillLevel.BEGINNER,
            candles = listOf(
                CandleData(0.28f, 0.48f, 0.25f, 0.46f),
                CandleData(0.46f, 0.62f, 0.44f, 0.60f),
                CandleData(0.60f, 0.86f, 0.55f, 0.58f),
                CandleData(0.58f, 0.60f, 0.36f, 0.38f)
            ),
            resistanceLine = 0.84f,
            psychology = "Buyers price ko upar le gaye par resistance par sellers ne poora gain wipe out kar diya. Lambi upper wick clear selling pressure dikhati hai.",
            entryRule = "Shooting Star ke Low ke niche agli red candle break kare tab SELL.",
            stopLossRule = "Shooting Star ke High ke upar SL lagayein.",
            mistakeToAvoid = "Jab tak low break na ho, sirf wick dekh kar jaldi short mat karo."
        ),
        PatternCard(
            id = "p_bull_engulfing",
            name = "Bullish Engulfing",
            hinglishTitle = "Bullish Engulfing (Power Shift)",
            category = PatternCategory.CANDLESTICK,
            bias = SignalBias.BULLISH,
            level = SkillLevel.BEGINNER,
            candles = listOf(
                CandleData(0.72f, 0.74f, 0.55f, 0.57f),
                CandleData(0.57f, 0.59f, 0.38f, 0.42f),
                CandleData(0.39f, 0.68f, 0.37f, 0.65f),
                CandleData(0.65f, 0.82f, 0.62f, 0.79f)
            ),
            supportLine = 0.38f,
            psychology = "Pichli chhoti red candle ko agli badi green candle poori tarah nigal (engulf) leti hai — matlab buyers ne market ka control wapas le liya.",
            entryRule = "Engulfing green candle close hone par ya uske high break par BUY.",
            stopLossRule = "2-candle pattern ke lowest low ke niche SL rakhein.",
            mistakeToAvoid = "Agar engulfing candle bahut hi badi ho gayi hai toh SL door ho jaata hai — pullback ka wait karo."
        ),
        PatternCard(
            id = "p_morning_star",
            name = "Morning Star",
            hinglishTitle = "Morning Star (3-Candle Reversal)",
            category = PatternCategory.CANDLESTICK,
            bias = SignalBias.BULLISH,
            level = SkillLevel.PRO,
            candles = listOf(
                CandleData(0.78f, 0.80f, 0.45f, 0.48f),
                CandleData(0.45f, 0.49f, 0.35f, 0.43f),
                CandleData(0.46f, 0.74f, 0.44f, 0.71f),
                CandleData(0.71f, 0.85f, 0.68f, 0.82f)
            ),
            supportLine = 0.36f,
            psychology = "1st candle strong red (sellers), 2nd chhoti indecision candle (sellers thak gaye), 3rd strong green candle (buyers ki entry).",
            entryRule = "3rd green candle ke close par BUY entry lein.",
            stopLossRule = "Middle star candle ke low ke niche SL.",
            mistakeToAvoid = "3rd candle kam se kam 1st red candle ke 50% upar close honi chahiye."
        ),
        PatternCard(
            id = "p_doji",
            name = "Doji",
            hinglishTitle = "Doji (Market Indecision)",
            category = PatternCategory.CANDLESTICK,
            bias = SignalBias.NEUTRAL,
            level = SkillLevel.BEGINNER,
            candles = listOf(
                CandleData(0.35f, 0.56f, 0.33f, 0.54f),
                CandleData(0.54f, 0.74f, 0.34f, 0.55f),
                CandleData(0.55f, 0.72f, 0.50f, 0.69f)
            ),
            psychology = "Open aur Close lagbhag barabar — buyers aur sellers mein barabar ki takkar. Ye trend pause ya potential turning point ka signal hai.",
            entryRule = "Doji par trade nahi lete — agli candle jis side break kare us side follow karein.",
            stopLossRule = "Confirmation candle ke opposite end par SL.",
            mistakeToAvoid = "Doji dekhte hi reversal assume kar lena sabse common galti hai."
        ),
        PatternCard(
            id = "p_double_bottom",
            name = "Double Bottom (W)",
            hinglishTitle = "W Pattern • Bullish Reversal",
            category = PatternCategory.CHART,
            bias = SignalBias.BULLISH,
            level = SkillLevel.BEGINNER,
            candles = listOf(
                CandleData(0.75f, 0.78f, 0.50f, 0.52f),
                CandleData(0.52f, 0.54f, 0.25f, 0.28f),
                CandleData(0.28f, 0.55f, 0.27f, 0.52f),
                CandleData(0.52f, 0.54f, 0.27f, 0.30f),
                CandleData(0.30f, 0.58f, 0.29f, 0.56f),
                CandleData(0.56f, 0.82f, 0.54f, 0.80f)
            ),
            supportLine = 0.26f,
            resistanceLine = 0.55f,
            psychology = "Price ne do baar ek hi support ko test kiya aur dono baar buyers ne defend kiya — strong 'W' shape accumulation dikhata hai.",
            entryRule = "Neckline (beech ka high) ke upar strong candle close hone par BUY.",
            stopLossRule = "2nd bottom ya neckline breakdown ke niche SL.",
            mistakeToAvoid = "Neckline break hone se pehle entry lena risky hota hai agar trend strong down ho."
        ),
        PatternCard(
            id = "p_head_shoulders",
            name = "Head & Shoulders",
            hinglishTitle = "Head & Shoulders • Bearish Breakdown",
            category = PatternCategory.CHART,
            bias = SignalBias.BEARISH,
            level = SkillLevel.PRO,
            candles = listOf(
                CandleData(0.35f, 0.62f, 0.34f, 0.58f),
                CandleData(0.58f, 0.60f, 0.42f, 0.44f),
                CandleData(0.44f, 0.85f, 0.43f, 0.80f),
                CandleData(0.80f, 0.82f, 0.41f, 0.43f),
                CandleData(0.43f, 0.64f, 0.42f, 0.60f),
                CandleData(0.60f, 0.61f, 0.22f, 0.25f)
            ),
            supportLine = 0.43f,
            psychology = "Left Shoulder, phir higher Head, par Right Shoulder par buyers pehle jitna high nahi le jaa paaye — lower high buyers ki kamzori dikhata hai.",
            entryRule = "Neckline support niche break + close hone par SELL/Short.",
            stopLossRule = "Right Shoulder ke high ke upar SL.",
            mistakeToAvoid = "Neckline tootne se pehle short mat karo — market sideways bhi ho sakta hai."
        ),
        PatternCard(
            id = "p_bull_flag",
            name = "Bull Flag",
            hinglishTitle = "Flag & Pole • Trend Continuation",
            category = PatternCategory.CHART,
            bias = SignalBias.BULLISH,
            level = SkillLevel.PRO,
            candles = listOf(
                CandleData(0.18f, 0.42f, 0.16f, 0.40f),
                CandleData(0.40f, 0.66f, 0.38f, 0.64f),
                CandleData(0.64f, 0.66f, 0.56f, 0.58f),
                CandleData(0.58f, 0.62f, 0.52f, 0.54f),
                CandleData(0.54f, 0.60f, 0.50f, 0.56f),
                CandleData(0.56f, 0.86f, 0.55f, 0.84f)
            ),
            resistanceLine = 0.64f,
            psychology = "Tez rally (Pole) ke baad chhoti controlled pullback consolidation (Flag) aati hai jahan weak hands nikalte hain, phir agla explosive leg start hota hai.",
            entryRule = "Flag ki upper trendline ke upar volume ke saath breakout par BUY.",
            stopLossRule = "Flag ke lower boundary ke niche tight SL.",
            mistakeToAvoid = "Pullback agar Pole ke 50% se zyada niche aa jaaye toh setup weak ho jaata hai."
        )
    )
}
