package com.example.data

import com.example.model.CandleData
import com.example.model.GlossaryTerm
import com.example.model.QuizQuestion
import com.example.model.SimulationScenario
import com.example.model.SkillLevel
import com.example.model.TradeAction

object AcademyPracticeData {

    val quizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "q1",
            question = "Agar ek green candle ke niche bahut lambi wick hai aur body chhoti si upar bani hai (Support level par), toh ise kya kehte hain?",
            level = SkillLevel.BEGINNER,
            candles = listOf(
                CandleData(0.70f, 0.72f, 0.55f, 0.58f),
                CandleData(0.58f, 0.60f, 0.44f, 0.47f),
                CandleData(0.43f, 0.48f, 0.16f, 0.46f)
            ),
            options = listOf(
                "Shooting Star (Bearish)",
                "Bullish Hammer",
                "Bearish Engulfing",
                "Gravestone Doji"
            ),
            correctIndex = 1,
            explanation = "Sahi jawab! Support par bani chhoti body aur lambi lower wick wali candle ko Bullish Hammer kehte hain — iska matlab buyers ne niche se price reject karke upar push kiya."
        ),
        QuizQuestion(
            id = "q2",
            question = "Risk Management ke hisaab se ek Beginner ya Pro trader ko ek single trade mein apne total capital ka kitna risk lena chahiye?",
            level = SkillLevel.BEGINNER,
            options = listOf(
                "25% - 50% taaki jaldi double ho",
                "10% - 15% har trade mein",
                "Sirf 1% - 2% max risk",
                "Bina Stop-Loss ke full capital"
            ),
            correctIndex = 2,
            explanation = "Bilkul sahi! 1% se 2% risk rule aapke capital ko lambe drawdown (lagatar losses) se bachata hai aur trading career zinda rakhta hai."
        ),
        QuizQuestion(
            id = "q3",
            question = "Aapka capital ₹1,00,000 hai aur risk 1% (₹1,000). Entry ₹500 par aur Stop-Loss ₹480 par hai. Sahi Position Size (shares) kitni hogi?",
            level = SkillLevel.BEGINNER,
            options = listOf(
                "200 shares",
                "50 shares",
                "100 shares",
                "20 shares"
            ),
            correctIndex = 1,
            explanation = "Risk per share = ₹500 - ₹480 = ₹20. Quantity = Max Risk (₹1,000) ÷ ₹20 = 50 shares. Isse agar SL hit bhi hua toh loss exactly ₹1,000 hi hoga!"
        ),
        QuizQuestion(
            id = "q4",
            question = "Jab ek strong Resistance upar break hota hai, aur phir price wapas us level ko touch karke bounce karta hai, is concept ko kya kehte hain?",
            level = SkillLevel.BEGINNER,
            options = listOf(
                "Role Reversal (Resistance becomes Support)",
                "Revenge Trading",
                "Slippage",
                "Lower Circuit"
            ),
            correctIndex = 0,
            explanation = "Sahi! Ise S/R Flip ya Role Reversal kehte hain. Breakout ke baad retest par entry lena sabse clean price action setup hota hai."
        ),
        QuizQuestion(
            id = "q5",
            question = "Resistance ke upar price gaya lekin candle close hone se pehle lambi upper wick chhod kar wapas resistance ke niche close ho gaya. Ye kya signal hai?",
            level = SkillLevel.PRO,
            candles = listOf(
                CandleData(0.45f, 0.58f, 0.43f, 0.56f),
                CandleData(0.56f, 0.82f, 0.53f, 0.55f),
                CandleData(0.55f, 0.57f, 0.38f, 0.40f)
            ),
            options = listOf(
                "Strong Breakout, turant BUY karo",
                "Bull Trap / Fakeout warning",
                "Morning Star pattern",
                "Bull Flag continuation"
            ),
            correctIndex = 1,
            explanation = "Pro catch! Resistance ke upar close na ho paana aur lambi upper wick banana Fakeout (Bull Trap) dikhata hai. Yahan BUY karna dangerous hota hai."
        ),
        QuizQuestion(
            id = "q6",
            question = "Agar price naya Lower Low bana raha hai, lekin RSI indicator Higher Low bana raha hai, toh ise kya kehte hain?",
            level = SkillLevel.PRO,
            options = listOf(
                "Bearish Divergence",
                "Bullish Divergence",
                "Moving Average Crossover",
                "Volume Dry-up"
            ),
            correctIndex = 1,
            explanation = "Sahi jawab! Price gir raha hai par RSI higher low bana raha hai — matlab selling pressure khatam ho raha hai. Ise Bullish Divergence kehte hain."
        ),
        QuizQuestion(
            id = "q7",
            question = "Agar aapne lagatar 2 trades mein Stop-Loss hit kar diya aur ab gussa aa raha hai ki loss turant recover karna hai, toh Pro rule kya kehta hai?",
            level = SkillLevel.PRO,
            options = listOf(
                "Double quantity se next trade lo",
                "SL hata kar average down karo",
                "Terminal band karo aur aaj ke liye pause lo",
                "5-minute chart se 1-minute chart par shift ho jao"
            ),
            correctIndex = 2,
            explanation = "Master mindset! 2-Loss Rule aapko Revenge Trading se bachata hai. Gusse mein liya trade hamesha capital wipeout karta hai."
        ),
        QuizQuestion(
            id = "q8",
            question = "Intraday trading mein institutional average price check karne ke liye sabse zyada kaunsa indicator use hota hai?",
            level = SkillLevel.PRO,
            options = listOf(
                "VWAP (Volume Weighted Average Price)",
                "200 Weekly SMA",
                "Dividend Yield",
                "P/E Ratio"
            ),
            correctIndex = 0,
            explanation = "Correct! VWAP intraday traders aur institutions ke liye benchmark hota hai. VWAP ke upar bullish bias aur niche bearish bias mana jaata hai."
        )
    )

    val simulations: List<SimulationScenario> = listOf(
        SimulationScenario(
            id = "sim_hammer_support",
            title = "Demand Zone Hammer Bounce",
            symbolTag = "NIFTY 50 • 15m",
            timeframe = "15 Min",
            level = SkillLevel.BEGINNER,
            setupDescription = "Market lagatar gir kar major Support zone ₹24,180 par aaya hai. Yahan ek crisp Bullish Hammer bani aur agli green candle ne Hammer ka high break kiya.",
            setupCandles = listOf(
                CandleData(0.84f, 0.86f, 0.68f, 0.70f),
                CandleData(0.70f, 0.72f, 0.54f, 0.57f),
                CandleData(0.57f, 0.59f, 0.42f, 0.45f),
                CandleData(0.45f, 0.47f, 0.30f, 0.33f),
                CandleData(0.33f, 0.38f, 0.16f, 0.36f),
                CandleData(0.36f, 0.48f, 0.35f, 0.46f)
            ),
            outcomeCandles = listOf(
                CandleData(0.46f, 0.60f, 0.44f, 0.58f),
                CandleData(0.58f, 0.72f, 0.56f, 0.69f),
                CandleData(0.69f, 0.84f, 0.66f, 0.81f)
            ),
            supportLine = 0.20f,
            resistanceLine = 0.82f,
            bestAction = TradeAction.BUY,
            entryPriceLabel = "₹24,215",
            slPriceLabel = "₹24,165",
            targetPriceLabel = "₹24,335 (1:2.4 R:R)",
            explanation = "Support par Hammer + confirmation green candle ne clean reversal diya. SL Hammer low ke niche tight tha aur buyers ne price resistance tak push kar diya!"
        ),
        SimulationScenario(
            id = "sim_fakeout_trap",
            title = "Resistance Bull Trap (Fakeout)",
            symbolTag = "RELIANCE • 15m",
            timeframe = "15 Min",
            level = SkillLevel.PRO,
            setupDescription = "Price resistance ₹2,980 ke upar tezi se nikla par close nahi kar paya — ek lambi upper wick chhod kar wapas zone ke andar red close hua.",
            setupCandles = listOf(
                CandleData(0.38f, 0.52f, 0.36f, 0.50f),
                CandleData(0.50f, 0.60f, 0.47f, 0.58f),
                CandleData(0.58f, 0.64f, 0.52f, 0.61f),
                CandleData(0.61f, 0.86f, 0.58f, 0.60f),
                CandleData(0.60f, 0.62f, 0.46f, 0.48f)
            ),
            outcomeCandles = listOf(
                CandleData(0.48f, 0.50f, 0.34f, 0.36f),
                CandleData(0.36f, 0.39f, 0.22f, 0.24f),
                CandleData(0.24f, 0.27f, 0.14f, 0.17f)
            ),
            supportLine = 0.22f,
            resistanceLine = 0.64f,
            bestAction = TradeAction.SELL,
            entryPriceLabel = "₹2,958",
            slPriceLabel = "₹2,988",
            targetPriceLabel = "₹2,895 (1:2.1 R:R)",
            explanation = "Ye classic Bull Trap tha! Breakout buyers trap hue aur unke SL hit hone se tez downside sell-off aaya. Failed breakout par SELL (ya kam se kam BUY se bachna) Pro move hai."
        ),
        SimulationScenario(
            id = "sim_choppy_doji",
            title = "Mid-Range Choppy Indecision",
            symbolTag = "HDFCBANK • 5m",
            timeframe = "5 Min",
            level = SkillLevel.BEGINNER,
            setupDescription = "Market support aur resistance ke bilkul beech mein chhoti-chhoti Doji aur spinning candles bana raha hai — koi clear direction ya volume nahi hai.",
            setupCandles = listOf(
                CandleData(0.48f, 0.56f, 0.43f, 0.50f),
                CandleData(0.50f, 0.55f, 0.44f, 0.48f),
                CandleData(0.48f, 0.54f, 0.45f, 0.49f),
                CandleData(0.49f, 0.55f, 0.44f, 0.47f),
                CandleData(0.47f, 0.53f, 0.44f, 0.48f)
            ),
            outcomeCandles = listOf(
                CandleData(0.48f, 0.54f, 0.43f, 0.46f),
                CandleData(0.46f, 0.53f, 0.42f, 0.49f),
                CandleData(0.49f, 0.52f, 0.43f, 0.45f)
            ),
            supportLine = 0.24f,
            resistanceLine = 0.78f,
            bestAction = TradeAction.WAIT,
            entryPriceLabel = "No Entry",
            slPriceLabel = "Capital Safe",
            targetPriceLabel = "Wait for Zone",
            explanation = "No Trade is also a Position! Sideways/choppy range ke beech trade karne se sirf brokerage aur SL hits milte hain. Support ya Resistance ke paas aane ka wait karo."
        ),
        SimulationScenario(
            id = "sim_bull_flag",
            title = "Bull Flag Breakout + Volume",
            symbolTag = "TATAMOTORS • 1H",
            timeframe = "1 Hour",
            level = SkillLevel.PRO,
            setupDescription = "Strong green rally ke baad stock ne 3 chhoti red/pullback candles ka tight Flag banaya aur ab strong green candle ne Flag ke high ko break kiya hai.",
            setupCandles = listOf(
                CandleData(0.18f, 0.38f, 0.16f, 0.36f),
                CandleData(0.36f, 0.58f, 0.35f, 0.56f),
                CandleData(0.56f, 0.58f, 0.49f, 0.51f),
                CandleData(0.51f, 0.55f, 0.46f, 0.48f),
                CandleData(0.48f, 0.64f, 0.47f, 0.63f)
            ),
            outcomeCandles = listOf(
                CandleData(0.63f, 0.76f, 0.61f, 0.74f),
                CandleData(0.74f, 0.86f, 0.72f, 0.84f),
                CandleData(0.84f, 0.92f, 0.81f, 0.90f)
            ),
            supportLine = 0.46f,
            resistanceLine = 0.60f,
            bestAction = TradeAction.BUY,
            entryPriceLabel = "₹1,024",
            slPriceLabel = "₹1,004",
            targetPriceLabel = "₹1,072 (1:2.4 R:R)",
            explanation = "Strong uptrend + tight Flag pullback + breakout close = textbook trend continuation setup!"
        )
    )

    val glossaryTerms: List<GlossaryTerm> = listOf(
        GlossaryTerm(
            term = "Stop-Loss (SL)",
            fullForm = "Risk Protection Order",
            category = "Risk",
            meaning = "Ek pre-decided price jahan trade automatic close ho jaata hai taaki bada loss na ho.",
            example = "₹500 par share liya aur ₹490 ka SL lagaya — max loss ₹10/share fix."
        ),
        GlossaryTerm(
            term = "Risk : Reward (R:R)",
            fullForm = "Risk to Reward Ratio",
            category = "Risk",
            meaning = "Ek trade mein aap kitna rupaya risk kar rahe ho vs kitna profit target kar rahe ho.",
            example = "₹100 risk par ₹250 target = 1:2.5 Risk:Reward."
        ),
        GlossaryTerm(
            term = "Breakout",
            fullForm = "Key Level Breach",
            category = "Price Action",
            meaning = "Jab price kisi strong Resistance ya chart pattern ke upar volume ke saath close de.",
            example = "Stock 3 baar ₹300 par ruka, chauthi baar ₹304 par close = Breakout."
        ),
        GlossaryTerm(
            term = "Fakeout (Trap)",
            fullForm = "False Breakout",
            category = "Price Action",
            meaning = "Jab price level ke upar nikle par tik na paaye aur tezi se opposite side ghoom jaaye.",
            example = "Resistance par wick bana kar wapas andar close hona."
        ),
        GlossaryTerm(
            term = "VWAP",
            fullForm = "Volume Weighted Average Price",
            category = "Indicators",
            meaning = "Pure din ke volume aur price ka average level. Intraday mein institutional fair value batata hai.",
            example = "Price VWAP ke upar bounce kare toh bullish trend strong hota hai."
        ),
        GlossaryTerm(
            term = "EMA",
            fullForm = "Exponential Moving Average",
            category = "Indicators",
            meaning = "Recent prices ko zyada weight dene wala moving average (jaise 9 EMA, 21 EMA, 200 EMA).",
            example = "21 EMA uptrend mein dynamic support ka kaam karta hai."
        ),
        GlossaryTerm(
            term = "RSI",
            fullForm = "Relative Strength Index",
            category = "Indicators",
            meaning = "Momentum oscillator (0-100) jo buying/selling speed aur divergence dikhata hai.",
            example = "Price lower low banaye par RSI higher low = Bullish Divergence."
        ),
        GlossaryTerm(
            term = "Slippage",
            fullForm = "Execution Price Difference",
            category = "Execution",
            meaning = "Aapke soche hue price aur actual fill price ke beech ka farq, jo fast market mein Market Order se hota hai.",
            example = "₹100 par click kiya par order ₹101.20 par fill hua."
        ),
        GlossaryTerm(
            term = "Liquidity Sweep",
            fullForm = "Stop-Loss Hunt",
            category = "Pro Concepts",
            meaning = "Jab smart money retail traders ke obvious SL levels ke paas price le jaakar liquidity collect karta hai aur reverse karta hai.",
            example = "Equal lows ke thoda niche wick jaakar turant upar close hona."
        ),
        GlossaryTerm(
            term = "Trailing SL",
            fullForm = "Trailing Stop-Loss",
            category = "Risk",
            meaning = "Profit mein aane ke baad apne SL ko entry ya higher swing low par shift karna taaki profit lock ho jaaye.",
            example = "Entry ₹100, price ₹120 pahuncha toh SL ₹100 (cost) par le aana."
        )
    )
}
