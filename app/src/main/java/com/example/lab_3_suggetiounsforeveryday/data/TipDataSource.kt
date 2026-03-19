package com.example.lab_3_suggetiounsforeveryday.data

import android.content.Context
import com.example.lab_3_suggetiounsforeveryday.R
import com.example.lab_3_suggetiounsforeveryday.model.Tip

object TipDataSource {

    fun getTips(context: Context): List<Tip> {
        return listOf(
            Tip(1,  context.getString(R.string.tip1_title),  context.getString(R.string.tip1_desc),  context.getString(R.string.tip1_full),  R.drawable.tip1),
            Tip(2,  context.getString(R.string.tip2_title),  context.getString(R.string.tip2_desc),  context.getString(R.string.tip2_full),  R.drawable.tip2),
            Tip(3,  context.getString(R.string.tip3_title),  context.getString(R.string.tip3_desc),  context.getString(R.string.tip3_full),  R.drawable.tip3),
            Tip(4,  context.getString(R.string.tip4_title),  context.getString(R.string.tip4_desc),  context.getString(R.string.tip4_full),  R.drawable.tip4),
            Tip(5,  context.getString(R.string.tip5_title),  context.getString(R.string.tip5_desc),  context.getString(R.string.tip5_full),  R.drawable.tip5),
            Tip(6,  context.getString(R.string.tip6_title),  context.getString(R.string.tip6_desc),  context.getString(R.string.tip6_full),  R.drawable.tip6),
            Tip(7,  context.getString(R.string.tip7_title),  context.getString(R.string.tip7_desc),  context.getString(R.string.tip7_full),  R.drawable.tip7),
            Tip(8,  context.getString(R.string.tip8_title),  context.getString(R.string.tip8_desc),  context.getString(R.string.tip8_full),  R.drawable.tip8),
            Tip(9,  context.getString(R.string.tip9_title),  context.getString(R.string.tip9_desc),  context.getString(R.string.tip9_full),  R.drawable.tip9),
            Tip(10, context.getString(R.string.tip10_title), context.getString(R.string.tip10_desc), context.getString(R.string.tip10_full), R.drawable.tip10),
            Tip(11, context.getString(R.string.tip11_title), context.getString(R.string.tip11_desc), context.getString(R.string.tip11_full), R.drawable.tip11),
            Tip(12, context.getString(R.string.tip12_title), context.getString(R.string.tip12_desc), context.getString(R.string.tip12_full), R.drawable.tip12),
            Tip(13, context.getString(R.string.tip13_title), context.getString(R.string.tip13_desc), context.getString(R.string.tip13_full), R.drawable.tip13),
            Tip(14, context.getString(R.string.tip14_title), context.getString(R.string.tip14_desc), context.getString(R.string.tip14_full), R.drawable.tip14),
            Tip(15, context.getString(R.string.tip15_title), context.getString(R.string.tip15_desc), context.getString(R.string.tip15_full), R.drawable.tip15),
            Tip(16, context.getString(R.string.tip16_title), context.getString(R.string.tip16_desc), context.getString(R.string.tip16_full), R.drawable.tip16),
            Tip(17, context.getString(R.string.tip17_title), context.getString(R.string.tip17_desc), context.getString(R.string.tip17_full), R.drawable.tip17),
            Tip(18, context.getString(R.string.tip18_title), context.getString(R.string.tip18_desc), context.getString(R.string.tip18_full), R.drawable.tip18),
            Tip(19, context.getString(R.string.tip19_title), context.getString(R.string.tip19_desc), context.getString(R.string.tip19_full), R.drawable.tip19),
            Tip(20, context.getString(R.string.tip20_title), context.getString(R.string.tip20_desc), context.getString(R.string.tip20_full), R.drawable.tip20),
            Tip(21, context.getString(R.string.tip21_title), context.getString(R.string.tip21_desc), context.getString(R.string.tip21_full), R.drawable.tip21),
            Tip(22, context.getString(R.string.tip22_title), context.getString(R.string.tip22_desc), context.getString(R.string.tip22_full), R.drawable.tip22),
            Tip(23, context.getString(R.string.tip23_title), context.getString(R.string.tip23_desc), context.getString(R.string.tip23_full), R.drawable.tip23),
            Tip(24, context.getString(R.string.tip24_title), context.getString(R.string.tip24_desc), context.getString(R.string.tip24_full), R.drawable.tip24),
            Tip(25, context.getString(R.string.tip25_title), context.getString(R.string.tip25_desc), context.getString(R.string.tip25_full), R.drawable.tip25),
            Tip(26, context.getString(R.string.tip26_title), context.getString(R.string.tip26_desc), context.getString(R.string.tip26_full), R.drawable.tip26),
            Tip(27, context.getString(R.string.tip27_title), context.getString(R.string.tip27_desc), context.getString(R.string.tip27_full), R.drawable.tip27),
            Tip(28, context.getString(R.string.tip28_title), context.getString(R.string.tip28_desc), context.getString(R.string.tip28_full), R.drawable.tip28),
            Tip(29, context.getString(R.string.tip29_title), context.getString(R.string.tip29_desc), context.getString(R.string.tip29_full), R.drawable.tip29),
            Tip(30, context.getString(R.string.tip30_title), context.getString(R.string.tip30_desc), context.getString(R.string.tip30_full), R.drawable.tip30)
        )
    }
}
