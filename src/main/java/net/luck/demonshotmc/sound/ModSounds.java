package net.luck.demonshotmc.sound;

import net.luck.demonshotmc.DemonshotMod;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds
{
    //  These are all examples for me to read over on how to make a SoundGroup, GO to  Resources>sounds.json to add more for sounds
//    public static SoundEvent Test_Sound = registerSoundEvent("test_sound");
//    public static SoundEvent Test_Sound_Break = registerSoundEvent("test_sound_break");
//    public static SoundEvent Test_Sound_Walk = registerSoundEvent("test_sound_walk");
//    public static SoundEvent Test_Sound_Place = registerSoundEvent("test_sound_place");
//    public static SoundEvent Test_Sound_Block_Hit = registerSoundEvent("test_sound_block_hit");
//    public static final BlockSoundGroup Test_Sound_Group = new BlockSoundGroup(1f, 1f,
//            ModSounds.Test_Sound_Break, ModSounds.Test_Sound_Walk, ModSounds.Test_Sound_Place,
//            ModSounds.Test_Sound_Block_Hit, ModSounds.Test_Sound_Walk);

    public static SoundEvent Wilderness_Forge = registerSoundEvent("wilderness_forge_music_disc");

    private static SoundEvent registerSoundEvent(String name)
    {
        Identifier id = new Identifier(DemonshotMod.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

}
