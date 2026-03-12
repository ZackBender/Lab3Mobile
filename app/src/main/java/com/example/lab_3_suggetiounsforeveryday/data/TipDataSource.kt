package com.example.lab_3_suggetiounsforeveryday.data

import com.example.lab_3_suggetiounsforeveryday.R
import com.example.lab_3_suggetiounsforeveryday.model.Tip

object TipDataSource {

    fun getTips(): List<Tip> {
        return listOf(

            Tip(1,"Gain Staging","Set proper input levels","Proper gain staging ensures clean signal flow and prevents clipping in your mix.",R.drawable.tip1),
            Tip(2,"High Pass Filter","Remove unnecessary low frequencies","Use high pass filters to remove rumble and low-end noise from tracks that don't need bass.",R.drawable.tip2),
            Tip(3,"Mix in Mono","Check your mix in mono","Mono monitoring helps detect phase issues and balance problems.",R.drawable.tip3),
            Tip(4,"Reference Tracks","Compare with professional tracks","Reference tracks help you understand loudness, tone and balance.",R.drawable.tip4),
            Tip(5,"Cut Before Boost","Use subtractive EQ first","Reducing problematic frequencies often sounds more natural than boosting.",R.drawable.tip5),

            Tip(6,"Use Panning","Place instruments in stereo field","Panning separates instruments and creates width in the mix.",R.drawable.tip6),
            Tip(7,"Control Reverb","Avoid excessive reverb","Too much reverb can make the mix muddy and unfocused.",R.drawable.tip7),
            Tip(8,"Compression Control","Use compression carefully","Compression controls dynamics but overuse can kill energy.",R.drawable.tip8),
            Tip(9,"Layer Sounds","Combine multiple sounds","Layering instruments creates richer textures.",R.drawable.tip9),
            Tip(10,"Volume Automation","Automate volume levels","Automation helps maintain balance throughout the song.",R.drawable.tip10),

            Tip(11,"Check with Headphones","Listen in headphones","Headphones reveal details missed on speakers.",R.drawable.tip11),
            Tip(12,"Different Speakers","Test on different systems","A good mix should translate across devices.",R.drawable.tip12),
            Tip(13,"Add Saturation","Use subtle saturation","Saturation adds warmth and harmonics.",R.drawable.tip13),
            Tip(14,"Leave Headroom","Keep space for mastering","Leave about -6 dB headroom for mastering.",R.drawable.tip14),
            Tip(15,"Organize Session","Keep your project organized","Name tracks and use colors to stay efficient.",R.drawable.tip15),

            Tip(16,"Bus Channels","Use group buses","Processing groups saves CPU and keeps mixes consistent.",R.drawable.tip16),
            Tip(17,"Control Low End","Manage bass frequencies","Kick and bass should not fight for space.",R.drawable.tip17),
            Tip(18,"Sidechain","Use sidechain compression","Sidechain helps create rhythm and clarity.",R.drawable.tip18),
            Tip(19,"Avoid Clipping","Watch your levels","Clipping causes distortion and ruins mixes.",R.drawable.tip19),
            Tip(20,"Creative Delay","Use delay for depth","Delay effects create space and rhythmic echoes.",R.drawable.tip20),

            Tip(21,"Take Breaks","Rest your ears","Ear fatigue reduces mixing accuracy.",R.drawable.tip21),
            Tip(22,"Balance First","Set levels before plugins","A good balance solves most mix problems.",R.drawable.tip22),
            Tip(23,"Stereo Imaging","Use stereo width carefully","Too much widening can cause phase problems.",R.drawable.tip23),
            Tip(24,"Check Phase","Monitor phase relationships","Phase issues weaken the sound.",R.drawable.tip24),
            Tip(25,"Short Reverbs","Use small room reverbs","Short reverbs keep mixes clean.",R.drawable.tip25),

            Tip(26,"Keep Mix Clean","Avoid overcrowded mixes","Too many elements reduce clarity.",R.drawable.tip26),
            Tip(27,"Watch Levels","Maintain proper track levels","Balanced levels improve overall sound.",R.drawable.tip27),
            Tip(28,"Effect Automation","Automate effects","Automation keeps mixes dynamic.",R.drawable.tip28),
            Tip(29,"Low Volume Test","Listen quietly","If it sounds good quietly, balance is correct.",R.drawable.tip29),
            Tip(30,"Trust Your Ears","Use your judgment","Rules help, but ears decide.",R.drawable.tip30),
            Tip(31,"Keep Learning","Study new techniques","Audio engineering is a continuous learning process.",R.drawable.tip31)
        )
    }
}