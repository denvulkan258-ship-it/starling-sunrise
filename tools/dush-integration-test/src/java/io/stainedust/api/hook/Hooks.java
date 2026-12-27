package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.hook.AddAttributeTooltips;
import io.stainedust.api.hook.AddClientReloadListeners;
import io.stainedust.api.hook.AddDestroyEffects;
import io.stainedust.api.hook.AddHitEffects;
import io.stainedust.api.hook.AddPackFinders;
import io.stainedust.api.hook.Add;
import io.stainedust.api.hook.AddSectionGeometry;
import io.stainedust.api.hook.AddServerReloadListeners;
import io.stainedust.api.hook.AdjacentBlockPathType;
import io.stainedust.api.hook.AffectNeighborsAfterRemoval;
import io.stainedust.api.hook.AlterGround;
import io.stainedust.api.hook.AnalogOutput;
import io.stainedust.api.hook.AnimalTame;
import io.stainedust.api.hook.AnimateTick;
import io.stainedust.api.hook.AnvilCraftPost;
import io.stainedust.api.hook.AnvilCraftPre;
import io.stainedust.api.hook.AnvilDamaged;
import io.stainedust.api.hook.AnvilUpdate;
import io.stainedust.api.hook.ApplyEnchantments;
import io.stainedust.api.hook.ArmPoseTransform;
import io.stainedust.api.hook.ArmorHurt;
import io.stainedust.api.hook.ArmorStandManipulate;
import io.stainedust.api.hook.ArrowLoose;
import io.stainedust.api.hook.ArrowNock;
import io.stainedust.api.hook.AttackEntity;
import io.stainedust.api.hook.BabyEntitySpawn;
import io.stainedust.api.hook.BeaconColorMultiplier;
import io.stainedust.api.hook.BeaconStateChange;
import io.stainedust.api.hook.BellRing;
import io.stainedust.api.hook.BiomeColors;
import io.stainedust.api.hook.BlockBreakProgressUpdate;
import io.stainedust.api.hook.BlockBurn;
import io.stainedust.api.hook.BlockChanged;
import io.stainedust.api.hook.BlockCloneItem;
import io.stainedust.api.hook.BlockCook;
import io.stainedust.api.hook.BlockDamageAbort;
import io.stainedust.api.hook.BlockDispenseArmor;
import io.stainedust.api.hook.BlockDrops;
import io.stainedust.api.hook.BlockEntity;
import io.stainedust.api.hook.BlockEntityClientTick;
import io.stainedust.api.hook.BlockEntityDataReceived;
import io.stainedust.api.hook.BlockEntityLoadAdditional;
import io.stainedust.api.hook.BlockEntityOnLoad;
import io.stainedust.api.hook.BlockEntityRenderBoundingBox;
import io.stainedust.api.hook.BlockEntitySaveAdditional;
import io.stainedust.api.hook.BlockEntitySubmit;
import io.stainedust.api.hook.BlockEntityTick;
import io.stainedust.api.hook.BlockEntityTypeAddBlocks;
import io.stainedust.api.hook.BlockEntityUpdateTag;
import io.stainedust.api.hook.BlockEntityViewDistance;
import io.stainedust.api.hook.BlockExtraModels;
import io.stainedust.api.hook.BlockJumpFactor;
import io.stainedust.api.hook.BlockSpeedFactor;
import io.stainedust.api.hook.BlockFade;
import io.stainedust.api.hook.BlockFailedDispense;
import io.stainedust.api.hook.BlockForm;
import io.stainedust.api.hook.BlockGrowFeature;
import io.stainedust.api.hook.BlockHighlight;
import io.stainedust.api.hook.BlockIgnite;
import io.stainedust.api.hook.BlockInteractionRange;
import io.stainedust.api.hook.FallOn;
import io.stainedust.api.hook.BounceOn;
import io.stainedust.api.hook.BlockLockCheck;
import io.stainedust.api.hook.OnPlace;
import io.stainedust.api.hook.BlockPathType;
import io.stainedust.api.hook.BlockReceiveGame;
import io.stainedust.api.hook.BlockRenderVisibility;
import io.stainedust.api.hook.BlockShearEntity;
import io.stainedust.api.hook.BlockSignal;
import io.stainedust.api.hook.BlockSpread;
import io.stainedust.api.hook.IsSlimeBlock;
import io.stainedust.api.hook.IsStickyBlock;
import io.stainedust.api.hook.CanStickTo;
import io.stainedust.api.hook.BlockToolModification;
import io.stainedust.api.hook.UseItemOn;
import io.stainedust.api.hook.UseWithoutItem;
import io.stainedust.api.hook.Blocks;
import io.stainedust.api.hook.Bonemeal;
import io.stainedust.api.hook.BossBar;
import io.stainedust.api.hook.BounceRestitution;
import io.stainedust.api.hook.BreakBlock;
import io.stainedust.api.hook.BreakProgressPositions;
import io.stainedust.api.hook.BrewingFuel;
import io.stainedust.api.hook.BrewingStart;
import io.stainedust.api.hook.BroadcastMessage;
import io.stainedust.api.hook.BucketEmpty;
import io.stainedust.api.hook.BuildCreativeModeTabContents;
import io.stainedust.api.hook.CalculatePlayerTurn;
import io.stainedust.api.hook.CameraDistance;
import io.stainedust.api.hook.CameraPosition;
import io.stainedust.api.hook.CameraReadNote0;
import io.stainedust.api.hook.CameraSubmersion;
import io.stainedust.api.hook.CameraTypeCycle;
import io.stainedust.api.hook.CampfireStart;
import io.stainedust.api.hook.CanBeConnectedTo;
import io.stainedust.api.hook.CanBeHydrated;
import io.stainedust.api.hook.CanContinueSleeping;
import io.stainedust.api.hook.CanContinueUsing;
import io.stainedust.api.hook.CanDropFromExplosion;
import io.stainedust.api.hook.CanEat;
import io.stainedust.api.hook.CanEntityDestroy;
import io.stainedust.api.hook.CanEquip;
import io.stainedust.api.hook.CanFitInsideContainerItems;
import io.stainedust.api.hook.CanGrindstoneRepair;
import io.stainedust.api.hook.CanHarvestBlock;
import io.stainedust.api.hook.CanPerformAction;
import io.stainedust.api.hook.CanPlaceItem;
import io.stainedust.api.hook.CanPlaceLiquid;
import io.stainedust.api.hook.CanPlayerSleep;
import io.stainedust.api.hook.CanRiderInteract;
import io.stainedust.api.hook.CanStartSwimming;
import io.stainedust.api.hook.CanSurvive;
import io.stainedust.api.hook.CanSustainPlant;
import io.stainedust.api.hook.CanTakeItemThroughFace;
import io.stainedust.api.hook.ChatRecipient;
import io.stainedust.api.hook.ChatSuggestionApplied;
import io.stainedust.api.hook.ChunkDataLoad;
import io.stainedust.api.hook.ChunkDataSave;
import io.stainedust.api.hook.ChunkLoad;
import io.stainedust.api.hook.ChunkRefsNote0;
import io.stainedust.api.hook.ChunkTicketLevelUpdated;
import io.stainedust.api.hook.ChunkUnload;
import io.stainedust.api.hook.ChunkWatch;
import io.stainedust.api.hook.ChunkSent;
import io.stainedust.api.hook.ChunkUnwatch;
import io.stainedust.api.hook.ClientAttackTarget;
import io.stainedust.api.hook.ClientBlockChanged;
import io.stainedust.api.hook.ClientBreakProgress;
import io.stainedust.api.hook.ClientChat;
import io.stainedust.api.hook.ClientChatReceived;
import io.stainedust.api.hook.ClientChunkLoad;
import io.stainedust.api.hook.ClientChunkUnload;
import io.stainedust.api.hook.ClientFireworks;
import io.stainedust.api.hook.WindowFocused;
import io.stainedust.api.hook.ClientIdentity;
import io.stainedust.api.hook.ClientInformationUpdated;
import io.stainedust.api.hook.InputOptions;
import io.stainedust.api.hook.ClientLevelLoad;
import io.stainedust.api.hook.ClientLevelUnload;
import io.stainedust.api.hook.ClientMiningPredict;
import io.stainedust.api.hook.ClientOptionsNote0;
import io.stainedust.api.hook.ClientPacket;
import io.stainedust.api.hook.ClientPacketSend;
import io.stainedust.api.hook.ClientParticleAdd;
import io.stainedust.api.hook.ClientParticles;
import io.stainedust.api.hook.ClientPauseChangePre;
import io.stainedust.api.hook.ClientPauseChangePost;
import io.stainedust.api.hook.ClientPick;
import io.stainedust.api.hook.ClientPlayerChangeGameType;
import io.stainedust.api.hook.ClientPlayerClone;
import io.stainedust.api.hook.ClientPlayerLoggingIn;
import io.stainedust.api.hook.ClientPlayerLoggingOut;
import io.stainedust.api.hook.ClientResourcesReloaded;
import io.stainedust.api.hook.MenuBackground;
import io.stainedust.api.hook.ClientServer;
import io.stainedust.api.hook.ClientSetup;
import io.stainedust.api.hook.ClientStopped;
import io.stainedust.api.hook.ClientStopping;
import io.stainedust.api.hook.ClientTakeItemEntity;
import io.stainedust.api.hook.ClientTickPost;
import io.stainedust.api.hook.ClientTickPre;
import io.stainedust.api.hook.CloneItemStack;
import io.stainedust.api.hook.CollisionShape;
import io.stainedust.api.hook.UpdateShape;
import io.stainedust.api.hook.ComponentHover;
import io.stainedust.api.hook.ComponentTypes;
import io.stainedust.api.hook.CompostItem;
import io.stainedust.api.hook.ComputeCameraAngles;
import io.stainedust.api.hook.ComputeFogColor;
import io.stainedust.api.hook.ComputeFov;
import io.stainedust.api.hook.ComputeFovModifier;
import io.stainedust.api.hook.ConnectsTo;
import io.stainedust.api.hook.ConsoleLine;
import io.stainedust.api.hook.ConsumeEffect;
import io.stainedust.api.hook.ContainedFluid;
import io.stainedust.api.hook.ContainerLootFilled;
import io.stainedust.api.hook.ContainerOpened;
import io.stainedust.api.hook.ContentsChanged;
import io.stainedust.api.hook.CrafterCraft;
import io.stainedust.api.hook.CraftingRemainder;
import io.stainedust.api.hook.CreateFluidSource;
import io.stainedust.api.hook.CreateSkullModels;
import io.stainedust.api.hook.CreateSpawnPosition;
import io.stainedust.api.hook.CreativeSlot;
import io.stainedust.api.hook.CreatorModId;
import io.stainedust.api.hook.CreeperIgnite;
import io.stainedust.api.hook.CreeperPower;
import io.stainedust.api.hook.CriticalHit;
import io.stainedust.api.hook.CropGrowPre;
import io.stainedust.api.hook.CropGrowPost;
import io.stainedust.api.hook.CustomClickAction;
import io.stainedust.api.hook.ModifyCustomSpawners;
import io.stainedust.api.hook.CustomizeBossEventProgress;
import io.stainedust.api.hook.CustomizeChatOverlay;
import io.stainedust.api.hook.DamageItem;
import io.stainedust.api.hook.DataMapsUpdated;
import io.stainedust.api.hook.DataPackFiles;
import io.stainedust.api.hook.DatapackSync;
import io.stainedust.api.hook.DefaultComponentsBound;
import io.stainedust.api.hook.DestroyProgress;
import io.stainedust.api.hook.DifficultyChanged;
import io.stainedust.api.hook.DispenseItem;
import io.stainedust.api.hook.DispenseMethod;
import io.stainedust.api.hook.DragonFightTick;
import io.stainedust.api.hook.DragonFightWon;
import io.stainedust.api.hook.DragonRespawnStage;
import io.stainedust.api.hook.DrawContext;
import io.stainedust.api.hook.BlockEntityDrawContext;
import io.stainedust.api.hook.EffectParticleModification;
import io.stainedust.api.hook.Emissive;
import io.stainedust.api.hook.EmptyContents;
import io.stainedust.api.hook.EnchantItem;
import io.stainedust.api.hook.EnchantPowerBonus;
import io.stainedust.api.hook.EnchantedBlockLoot;
import io.stainedust.api.hook.EnchantedEntityLoot;
import io.stainedust.api.hook.EnchantmentLevelSet;
import io.stainedust.api.hook.EndCrystalDestroyed;
import io.stainedust.api.hook.EnderEntityTeleport;
import io.stainedust.api.hook.EndermanAnger;
import io.stainedust.api.hook.EnderPearlTeleport;
import io.stainedust.api.hook.EntitiesLoad;
import io.stainedust.api.hook.EntitiesUnload;
import io.stainedust.api.hook.EntityBreakDoor;
import io.stainedust.api.hook.EntityBreed;
import io.stainedust.api.hook.EntityChangeBlock;
import io.stainedust.api.hook.EntityChangeBlockPre;
import io.stainedust.api.hook.EntityConstructing;
import io.stainedust.api.hook.EntityDropItem;
import io.stainedust.api.hook.EntityEnterBlock;
import io.stainedust.api.hook.EntityEnterLoveMode;
import io.stainedust.api.hook.EntityEnteringSection;
import io.stainedust.api.hook.EntityInside;
import io.stainedust.api.hook.EntityInteract;
import io.stainedust.api.hook.EntityInteractSpecific;
import io.stainedust.api.hook.EntityInvulnerabilityCheck;
import io.stainedust.api.hook.PlayerTickPre;
import io.stainedust.api.hook.PlayerTickPost;
import io.stainedust.api.hook.EntityJoinLevel;
import io.stainedust.api.hook.EntityLeaveLevel;
import io.stainedust.api.hook.EntityMobGriefing;
import io.stainedust.api.hook.EntityMove;
import io.stainedust.api.hook.EntityOutline;
import io.stainedust.api.hook.EntityPlace;
import io.stainedust.api.hook.EntityPortal;
import io.stainedust.api.hook.EntityPoseChange;
import io.stainedust.api.hook.EntitySize;
import io.stainedust.api.hook.EntityStruckByLightning;
import io.stainedust.api.hook.EntityTame;
import io.stainedust.api.hook.EntityTeleport;
import io.stainedust.api.hook.EntityTickPost;
import io.stainedust.api.hook.EntityTickPre;
import io.stainedust.api.hook.EntityToggleGlide;
import io.stainedust.api.hook.EntityTravelToDimension;
import io.stainedust.api.hook.EntityUnleash;
import io.stainedust.api.hook.ExpBottle;
import io.stainedust.api.hook.ExpDrop;
import io.stainedust.api.hook.ExperienceOrbCanMerge;
import io.stainedust.api.hook.ExperienceOrbMerge;
import io.stainedust.api.hook.ExplosionDetonate;
import io.stainedust.api.hook.ExplosionKnockback;
import io.stainedust.api.hook.ExplosionPrime;
import io.stainedust.api.hook.ExplosionResistance;
import io.stainedust.api.hook.ExplosionStart;
import io.stainedust.api.hook.ExtendPoiTypes;
import io.stainedust.api.hook.ExtractBlockScreenEffect;
import io.stainedust.api.hook.FallingTick;
import io.stainedust.api.hook.FarmlandTrample;
import io.stainedust.api.hook.FenceGateInWall;
import io.stainedust.api.hook.FillBucket;
import io.stainedust.api.hook.FinalizeSpawn;
import io.stainedust.api.hook.FireOdds;
import io.stainedust.api.hook.FireworkExplode;
import io.stainedust.api.hook.FishingMedium;
import io.stainedust.api.hook.FlipFrame;
import io.stainedust.api.hook.FluidFlow;
import io.stainedust.api.hook.FluidLevelChange;
import io.stainedust.api.hook.FluidPassage;
import io.stainedust.api.hook.FluidPlaceBlock;
import io.stainedust.api.hook.FluidRules;
import io.stainedust.api.hook.FluidTick;
import io.stainedust.api.hook.FluidTooltip;
import io.stainedust.api.hook.FoodLevelChanged;
import io.stainedust.api.hook.FrameGraphContext;
import io.stainedust.api.hook.FrameGraphSetup;
import io.stainedust.api.hook.FramerateLimit;
import io.stainedust.api.hook.Friction;
import io.stainedust.api.hook.FurnaceBurn;
import io.stainedust.api.hook.FurnaceSmelt;
import io.stainedust.api.hook.FurnaceStartSmelt;
import io.stainedust.api.hook.GameRuleChanged;
import io.stainedust.api.hook.GameShuttingDown;
import io.stainedust.api.hook.GatherEffectScreenTooltips;
import io.stainedust.api.hook.GatherSkippedAttributeTooltips;
import io.stainedust.api.hook.GazeDisguise;
import io.stainedust.api.hook.GeneralEntityHurt;
import io.stainedust.api.hook.GeneralEntityTick;
import io.stainedust.api.hook.GetArmPose;
import io.stainedust.api.hook.GetEnchantmentLevel;
import io.stainedust.api.hook.GrindstonePlace;
import io.stainedust.api.hook.GrindstoneTake;
import io.stainedust.api.hook.GuiLayerPost;
import io.stainedust.api.hook.GuiLayerPre;
import io.stainedust.api.hook.HandDrawn;
import io.stainedust.api.hook.HangingBreak;
import io.stainedust.api.hook.HangingPlace;
import io.stainedust.api.hook.HasAnalogOutput;
import io.stainedust.api.hook.HeldItemTint;
import io.stainedust.api.hook.HighlightTip;
import io.stainedust.api.hook.HopperInventorySearch;
import io.stainedust.api.hook.HopperPickupItem;
import io.stainedust.api.hook.PlayerSendMap;
import io.stainedust.api.hook.HotbarAttackIndicatorProgress;
import io.stainedust.api.hook.HumanoidSetupAnim;
import io.stainedust.api.hook.HurtEnemy;
import io.stainedust.api.hook.IgnitedByLava;
import io.stainedust.api.hook.Ingredient;
import io.stainedust.api.hook.InputKey;
import io.stainedust.api.hook.ProjectileImpact;
import io.stainedust.api.hook.EntityMount;
import io.stainedust.api.hook.InteractionKeyMappingTriggered;
import io.stainedust.api.hook.InventoryBlockStart;
import io.stainedust.api.hook.InventoryMoveItem;
import io.stainedust.api.hook.InventoryTick;
import io.stainedust.api.hook.IsBonemealSuccess;
import io.stainedust.api.hook.IsCombineRepairable;
import io.stainedust.api.hook.IsFertile;
import io.stainedust.api.hook.IsFireSource;
import io.stainedust.api.hook.IsLadder;
import io.stainedust.api.hook.IsNotReplaceableByPickAction;
import io.stainedust.api.hook.IsPathfindable;
import io.stainedust.api.hook.IsPiglinCurrency;
import io.stainedust.api.hook.IsPossibleToRespawnIn;
import io.stainedust.api.hook.IsPrimaryItemFor;
import io.stainedust.api.hook.IsScaffolding;
import io.stainedust.api.hook.IsShearable;
import io.stainedust.api.hook.IsSignalSource;
import io.stainedust.api.hook.IsValidBonemealTarget;
import io.stainedust.api.hook.IsValidBookShelf;
import io.stainedust.api.hook.ItemAfterVerticalCollision;
import io.stainedust.api.hook.OnLeftClickEntity;
import io.stainedust.api.hook.OnEntitySwing;
import io.stainedust.api.hook.ItemAttributeModifier;
import io.stainedust.api.hook.ItemBar;
import io.stainedust.api.hook.ItemComponentsNote0;
import io.stainedust.api.hook.ItemComponentsNote1;
import io.stainedust.api.hook.ItemComponentsNote2;
import io.stainedust.api.hook.ItemComponentsNote3;
import io.stainedust.api.hook.ItemComponentsNote4;
import io.stainedust.api.hook.CauldronLevelChanged;
import io.stainedust.api.hook.ItemConsumptionTeleport;
import io.stainedust.api.hook.ItemCrafted;
import io.stainedust.api.hook.ItemDecorations;
import io.stainedust.api.hook.ItemDestroyed;
import io.stainedust.api.hook.ItemExpire;
import io.stainedust.api.hook.ItemFished;
import io.stainedust.api.hook.ItemInteractMob;
import io.stainedust.api.hook.ItemModelProperty;
import io.stainedust.api.hook.ItemName;
import io.stainedust.api.hook.ItemPickedUp;
import io.stainedust.api.hook.ItemPickedUpPost;
import io.stainedust.api.hook.ItemSmelted;
import io.stainedust.api.hook.ItemSpawn;
import io.stainedust.api.hook.ItemStackedOnOther;
import io.stainedust.api.hook.ItemTooltip;
import io.stainedust.api.hook.ItemToss;
import io.stainedust.api.hook.Items;
import io.stainedust.api.hook.KeyMappingPre;
import io.stainedust.api.hook.LeavesDecay;
import io.stainedust.api.hook.LeftClickBlock;
import io.stainedust.api.hook.LeftClickEmpty;
import io.stainedust.api.hook.LevelBlockWritesNote0;
import io.stainedust.api.hook.LevelBlockWritesNote1;
import io.stainedust.api.hook.LevelLoad;
import io.stainedust.api.hook.LevelReadsNote0;
import io.stainedust.api.hook.LevelReadsNote1;
import io.stainedust.api.hook.LevelReadsNote3;
import io.stainedust.api.hook.LevelReadsNote2;
import io.stainedust.api.hook.LevelReadsNote4;
import io.stainedust.api.hook.LevelReadsNote5;
import io.stainedust.api.hook.LevelSave;
import io.stainedust.api.hook.PlayLevelSoundAtPosition;
import io.stainedust.api.hook.PlayLevelSoundAtEntity;
import io.stainedust.api.hook.LevelTickPost;
import io.stainedust.api.hook.LevelTickPre;
import io.stainedust.api.hook.LevelUnload;
import io.stainedust.api.hook.LightEmission;
import io.stainedust.api.hook.LightningStrike;
import io.stainedust.api.hook.LivingBreathe;
import io.stainedust.api.hook.LivingChangeTarget;
import io.stainedust.api.hook.LivingConversionPost;
import io.stainedust.api.hook.LivingConversionPre;
import io.stainedust.api.hook.LivingDamagePost;
import io.stainedust.api.hook.LivingDamagePre;
import io.stainedust.api.hook.LivingDeath;
import io.stainedust.api.hook.LivingDeathMessage;
import io.stainedust.api.hook.LivingDeathPost;
import io.stainedust.api.hook.LivingDeathProtection;
import io.stainedust.api.hook.LivingDestroyBlock;
import io.stainedust.api.hook.LivingDrops;
import io.stainedust.api.hook.GetEquipmentDropChance;
import io.stainedust.api.hook.LivingDrown;
import io.stainedust.api.hook.LivingEntityUseItemFinish;
import io.stainedust.api.hook.LivingEntityUseItemStart;
import io.stainedust.api.hook.LivingEntityUseItemStop;
import io.stainedust.api.hook.LivingEntityUseItemTick;
import io.stainedust.api.hook.LivingEquipmentChange;
import io.stainedust.api.hook.LivingExperienceDrop;
import io.stainedust.api.hook.LivingFall;
import io.stainedust.api.hook.LivingGetProjectile;
import io.stainedust.api.hook.LivingHeal;
import io.stainedust.api.hook.LivingIncomingDamage;
import io.stainedust.api.hook.LivingJump;
import io.stainedust.api.hook.LivingKnockback;
import io.stainedust.api.hook.LivingModelPosed;
import io.stainedust.api.hook.LivingJumpPower;
import io.stainedust.api.hook.LivingSpeed;
import io.stainedust.api.hook.LivingFlyingSpeed;
import io.stainedust.api.hook.LivingShieldBlock;
import io.stainedust.api.hook.LivingTravel;
import io.stainedust.api.hook.LivingTravelMoved;
import io.stainedust.api.hook.LivingUseTotem;
import io.stainedust.api.hook.LivingVisibility;
import io.stainedust.api.hook.LootDrops;
import io.stainedust.api.hook.LootTableLoad;
import io.stainedust.api.hook.MakesOpenTrapdoorAboveClimbable;
import io.stainedust.api.hook.MakesPiglinsNeutral;
import io.stainedust.api.hook.MapColor;
import io.stainedust.api.hook.MapDecorationTypes;
import io.stainedust.api.hook.MapDecorations;
import io.stainedust.api.hook.MayPlaceOn;
import io.stainedust.api.hook.MenuButton;
import io.stainedust.api.hook.MenuButtonValid;
import io.stainedust.api.hook.MenuClicked;
import io.stainedust.api.hook.MenuExtraData;
import io.stainedust.api.hook.MenuLinks;
import io.stainedust.api.hook.MenuPickAll;
import io.stainedust.api.hook.MenuQuickMove;
import io.stainedust.api.hook.MenuRemoved;
import io.stainedust.api.hook.MenuSlotChanged;
import io.stainedust.api.hook.MenuSlotRules;
import io.stainedust.api.hook.MenuSlotTake;
import io.stainedust.api.hook.MenuStillValid;
import io.stainedust.api.hook.MenuTransfer;
import io.stainedust.api.hook.MinecartPass;
import io.stainedust.api.hook.Mirror;
import io.stainedust.api.hook.MobDespawn;
import io.stainedust.api.hook.MobEffectApplicable;
import io.stainedust.api.hook.MobEffectAdded;
import io.stainedust.api.hook.MobEffectExpired;
import io.stainedust.api.hook.MobEffectRemove;
import io.stainedust.api.hook.MobSpawnPlacementCheck;
import io.stainedust.api.hook.MobSpawnPositionCheck;
import io.stainedust.api.hook.MobSplit;
import io.stainedust.api.hook.ModContainerViewers;
import io.stainedust.api.hook.ModMismatch;
import io.stainedust.api.hook.ModelBakingCompleted;
import io.stainedust.api.hook.ModifyDefaultComponents;
import io.stainedust.api.hook.MoistureChange;
import io.stainedust.api.hook.MouseButtonPost;
import io.stainedust.api.hook.MouseButtonPre;
import io.stainedust.api.hook.MouseScrolling;
import io.stainedust.api.hook.MovementInputUpdate;
import io.stainedust.api.hook.MuffleSoundsNote;
import io.stainedust.api.hook.Music;
import io.stainedust.api.hook.MusicLayers;
import io.stainedust.api.hook.MustSurvive;
import io.stainedust.api.hook.NoteBlockChange;
import io.stainedust.api.hook.PotentialSpawns;
import io.stainedust.api.hook.VillageSiege;
import io.stainedust.api.hook.NeighborChanged;
import io.stainedust.api.hook.NeighborNotify;
import io.stainedust.api.hook.NoteBlockPlay;
import io.stainedust.api.hook.Prepare;
import io.stainedust.api.hook.General;
import io.stainedust.api.hook.Capabilities;
import io.stainedust.api.hook.WorldEdits;
import io.stainedust.api.hook.OnBlockExploded;
import io.stainedust.api.hook.OnBlockPlacedBy;
import io.stainedust.api.hook.OnBlockStateChange;
import io.stainedust.api.hook.OnCaughtFire;
import io.stainedust.api.hook.OnChunkUnloaded;
import io.stainedust.api.hook.OnDestroyedByPlayer;
import io.stainedust.api.hook.OnDestroyedByPushReaction;
import io.stainedust.api.hook.OnDroppedByPlayer;
import io.stainedust.api.hook.ApplyEffectTick;
import io.stainedust.api.hook.OnEffectAdded;
import io.stainedust.api.hook.OnEntityItemUpdate;
import io.stainedust.api.hook.OnItemUseFirst;
import io.stainedust.api.hook.OnNeighborChange;
import io.stainedust.api.hook.OnSheared;
import io.stainedust.api.hook.OnStopUsing;
import io.stainedust.api.hook.OnTreeGrow;
import io.stainedust.api.hook.OnUseTick;
import io.stainedust.api.hook.OpenChat;
import io.stainedust.api.hook.PanelEvent;
import io.stainedust.api.hook.PerformBonemeal;
import io.stainedust.api.hook.PermissionsChanged;
import io.stainedust.api.hook.PickupXp;
import io.stainedust.api.hook.PistonCarriesBlockEntity;
import io.stainedust.api.hook.PistonPre;
import io.stainedust.api.hook.PistonPost;
import io.stainedust.api.hook.PistonPushReaction;
import io.stainedust.api.hook.PlaceLiquid;
import io.stainedust.api.hook.PlacementContext;
import io.stainedust.api.hook.PlayBreakSound;
import io.stainedust.api.hook.PlayHitSound;
import io.stainedust.api.hook.PlayerAdvancementDone;
import io.stainedust.api.hook.PlayerAdvancementProgress;
import io.stainedust.api.hook.PlayerArmSwing;
import io.stainedust.api.hook.PlayerAttackCooldownReset;
import io.stainedust.api.hook.PlayerBedEnter;
import io.stainedust.api.hook.PlayerBedLeave;
import io.stainedust.api.hook.PlayerBots;
import io.stainedust.api.hook.PlayerBreakSpeed;
import io.stainedust.api.hook.PlayerBrewedPotion;
import io.stainedust.api.hook.PlayerBucketEntity;
import io.stainedust.api.hook.PlayerBundleItemSelect;
import io.stainedust.api.hook.PlayerChangeBeaconEffect;
import io.stainedust.api.hook.PlayerChangedDimension;
import io.stainedust.api.hook.PlayerClientBrandNote0;
import io.stainedust.api.hook.PlayerClientLoadedWorld;
import io.stainedust.api.hook.PlayerClone;
import io.stainedust.api.hook.PlayerCommand;
import io.stainedust.api.hook.PlayerCommandsSent;
import io.stainedust.api.hook.PlayerContainerClose;
import io.stainedust.api.hook.PlayerContainerOpen;
import io.stainedust.api.hook.PlayerDeepSleep;
import io.stainedust.api.hook.PlayerDestroyItem;
import io.stainedust.api.hook.PlayerDestroyedBlock;
import io.stainedust.api.hook.PlayerEditBook;
import io.stainedust.api.hook.PlayerEggThrow;
import io.stainedust.api.hook.PlayerElytraBoost;
import io.stainedust.api.hook.PlayerEnchantItem;
import io.stainedust.api.hook.PlayerExpCooldownChange;
import io.stainedust.api.hook.PlayerFish;
import io.stainedust.api.hook.PlayerFlowerPotManipulate;
import io.stainedust.api.hook.PlayerFlyableFall;
import io.stainedust.api.hook.PlayerGameModeChanged;
import io.stainedust.api.hook.PlayerHandshake;
import io.stainedust.api.hook.PlayerHarvestCheck;
import io.stainedust.api.hook.PlayerHeartType;
import io.stainedust.api.hook.PlayerInput;
import io.stainedust.api.hook.PlayerInsertLecternBook;
import io.stainedust.api.hook.PlayerInventoryChanged;
import io.stainedust.api.hook.PlayerInventoryOpsNote0;
import io.stainedust.api.hook.PlayerItemCooldown;
import io.stainedust.api.hook.PlayerItemFrameChange;
import io.stainedust.api.hook.PlayerItemMend;
import io.stainedust.api.hook.PlayerItemSmithed;
import io.stainedust.api.hook.PlayerKicked;
import io.stainedust.api.hook.PlayerLecternPageChange;
import io.stainedust.api.hook.PlayerLevelChange;
import io.stainedust.api.hook.PlayerLoadFromFile;
import io.stainedust.api.hook.PlayerLoggedIn;
import io.stainedust.api.hook.PlayerLoggedOut;
import io.stainedust.api.hook.PlayerLogin;
import io.stainedust.api.hook.PlayerLoginProfile;
import io.stainedust.api.hook.PlayerLoomPatternSelect;
import io.stainedust.api.hook.PlayerMapFilled;
import io.stainedust.api.hook.PlayerMove;
import io.stainedust.api.hook.PlayerNameEntity;
import io.stainedust.api.hook.PlayerNameFormat;
import io.stainedust.api.hook.PlayerOpenSign;
import io.stainedust.api.hook.PlayerPassageCross;
import io.stainedust.api.hook.PlayerPickItem;
import io.stainedust.api.hook.PlayerPickupArrow;
import io.stainedust.api.hook.PlayerPong;
import io.stainedust.api.hook.PlayerRecipeBookClick;
import io.stainedust.api.hook.PlayerRecipeBookSettingsChange;
import io.stainedust.api.hook.PlayerRecipeDiscovered;
import io.stainedust.api.hook.PlayerRespawnPosition;
import io.stainedust.api.hook.PlayerRespawned;
import io.stainedust.api.hook.PlayerRiptide;
import io.stainedust.api.hook.PlayerSaveToFile;
import io.stainedust.api.hook.PlayerSetSpawn;
import io.stainedust.api.hook.PlayerShearEntity;
import io.stainedust.api.hook.PlayerShieldDisable;
import io.stainedust.api.hook.PlayerSpawnPhantoms;
import io.stainedust.api.hook.PlayerSprint;
import io.stainedust.api.hook.PlayerStartSpectatingEntity;
import io.stainedust.api.hook.PlayerStartTracking;
import io.stainedust.api.hook.PlayerStatAward;
import io.stainedust.api.hook.PlayerStatsNote0;
import io.stainedust.api.hook.PlayerStaysOnGroundSurface;
import io.stainedust.api.hook.PlayerStonecutterRecipeSelect;
import io.stainedust.api.hook.PlayerStopSpectatingEntity;
import io.stainedust.api.hook.PlayerStopTracking;
import io.stainedust.api.hook.PlayerSwapHands;
import io.stainedust.api.hook.PlayerSwapWithEquipmentSlot;
import io.stainedust.api.hook.PlayerSwitchHotbarSlotPost;
import io.stainedust.api.hook.PlayerSwitchHotbarSlotPre;
import io.stainedust.api.hook.PlayerTabListNameFormat;
import io.stainedust.api.hook.PlayerTakeLecternBook;
import io.stainedust.api.hook.PlayerTeleportEndGateway;
import io.stainedust.api.hook.PlayerTeleported;
import io.stainedust.api.hook.PlayerToggleEntityAgeLock;
import io.stainedust.api.hook.PlayerToggleFlight;
import io.stainedust.api.hook.PlayerToggleSneak;
import io.stainedust.api.hook.PlayerTurn;
import io.stainedust.api.hook.PlayerUnleashEntity;
import io.stainedust.api.hook.PlayerVelocity;
import io.stainedust.api.hook.PlayerXpChange;
import io.stainedust.api.hook.PlayerXpLevelChange;
import io.stainedust.api.hook.PortalCreate;
import io.stainedust.api.hook.PortalSpawn;
import io.stainedust.api.hook.PotionBrewPost;
import io.stainedust.api.hook.PotionBrewPre;
import io.stainedust.api.hook.PotionSplash;
import io.stainedust.api.hook.PreRemoveSideEffects;
import io.stainedust.api.hook.PrepareHopperTransfer;
import io.stainedust.api.hook.PrepareItemCraft;
import io.stainedust.api.hook.PrepareItemEnchant;
import io.stainedust.api.hook.PrepareRenderBuffersContext;
import io.stainedust.api.hook.PrepareRenderBuffers;
import io.stainedust.api.hook.PrepareSmithing;
import io.stainedust.api.hook.RaidSpawnWave;
import io.stainedust.api.hook.RaidStateChange;
import io.stainedust.api.hook.RailCanMakeSlopes;
import io.stainedust.api.hook.RailDirection;
import io.stainedust.api.hook.RailFlexible;
import io.stainedust.api.hook.RailValidShape;
import io.stainedust.api.hook.RandomTick;
import io.stainedust.api.hook.RecipeBookCategories;
import io.stainedust.api.hook.RecipeBookGhost;
import io.stainedust.api.hook.RecipeBookPlace;
import io.stainedust.api.hook.RecipePropertySets;
import io.stainedust.api.hook.RecipeSources;
import io.stainedust.api.hook.RecipesReceived;
import io.stainedust.api.hook.RefreshCommands;
import io.stainedust.api.hook.RegisterBehaviors;
import io.stainedust.api.hook.RegisterBlockStateModels;
import io.stainedust.api.hook.Color;
import io.stainedust.api.hook.RegisterBlockTintSources;
import io.stainedust.api.hook.RegisterCauldronFluidContent;
import io.stainedust.api.hook.RegisterCauldronInteraction;
import io.stainedust.api.hook.RegisterClientCommands;
import io.stainedust.api.hook.RegisterClientItemExtensions;
import io.stainedust.api.hook.RegisterClientTooltipComponentFactories;
import io.stainedust.api.hook.RegisterColorResolvers;
import io.stainedust.api.hook.RegisterCommands;
import io.stainedust.api.hook.RegisterConfigurationTasks;
import io.stainedust.api.hook.RegisterDebugEntries;
import io.stainedust.api.hook.RegisterDebugRenderers;
import io.stainedust.api.hook.RegisterDimensionTransitionScreen;
import io.stainedust.api.hook.RegisterEnchantmentEffects;
import io.stainedust.api.hook.Submit;
import io.stainedust.api.hook.RegisterEntityLayers;
import io.stainedust.api.hook.RegisterEntityRenderers;
import io.stainedust.api.hook.RegisterEntitySpectatorShaders;
import io.stainedust.api.hook.RegisterFluidModels;
import io.stainedust.api.hook.RegisterGameTests;
import io.stainedust.api.hook.RegisterGoals;
import io.stainedust.api.hook.RegisterGuiLayers;
import io.stainedust.api.hook.RegisterItemModels;
import io.stainedust.api.hook.RegisterItemTintSources;
import io.stainedust.api.hook.RegisterJsonAnimationTypes;
import io.stainedust.api.hook.RegisterLayerDefinitions;
import io.stainedust.api.hook.RegisterModelLoaders;
import io.stainedust.api.hook.RegisterParticleGroups;
import io.stainedust.api.hook.RegisterParticleProviders;
import io.stainedust.api.hook.RegisterPipelineModifiers;
import io.stainedust.api.hook.Title;
import io.stainedust.api.hook.RegisterPresetEditors;
import io.stainedust.api.hook.RegisterRangeSelectItemModelProperty;
import io.stainedust.api.hook.RegisterRenderControls;
import io.stainedust.api.hook.RegisterRenderPipelines;
import io.stainedust.api.hook.RegisterRenderStateModifiers;
import io.stainedust.api.hook.RegisterSelectItemModelProperty;
import io.stainedust.api.hook.RegisterSpecialModelRenderer;
import io.stainedust.api.hook.RegisterSpriteSources;
import io.stainedust.api.hook.RegisterTextureAtlases;
import io.stainedust.api.hook.RegisterVillagerProfessions;
import io.stainedust.api.hook.ReleaseUsing;
import io.stainedust.api.hook.RemoveBlock;
import io.stainedust.api.hook.RenderArm;
import io.stainedust.api.hook.RenderFog;
import io.stainedust.api.hook.RenderFramePost;
import io.stainedust.api.hook.RenderFramePre;
import io.stainedust.api.hook.RenderGuiPost;
import io.stainedust.api.hook.RenderGuiPre;
import io.stainedust.api.hook.RenderHand;
import io.stainedust.api.hook.RenderItemInFrame;
import io.stainedust.api.hook.RenderLevelStageContext;
import io.stainedust.api.hook.RenderLevelStage;
import io.stainedust.api.hook.RenderLivingPost;
import io.stainedust.api.hook.RenderLivingPre;
import io.stainedust.api.hook.RenderNameTagCanRender;
import io.stainedust.api.hook.RenderNameTagDoRender;
import io.stainedust.api.hook.RenderNeeds;
import io.stainedust.api.hook.RenderPlayerPost;
import io.stainedust.api.hook.RenderPlayerPre;
import io.stainedust.api.hook.RenderTooltipGatherComponents;
import io.stainedust.api.hook.RenderTooltipPre;
import io.stainedust.api.hook.RenderTooltipTexture;
import io.stainedust.api.hook.RenderViewTransform;
import io.stainedust.api.hook.ResolvePlayerSkin;
import io.stainedust.api.hook.ResourcePackStatus;
import io.stainedust.api.hook.RespawnPosition;
import io.stainedust.api.hook.RiderPosition;
import io.stainedust.api.hook.RightClickBlock;
import io.stainedust.api.hook.RightClickEmpty;
import io.stainedust.api.hook.RightClickItem;
import io.stainedust.api.hook.Rotate;
import io.stainedust.api.hook.ScreenCharTypedPre;
import io.stainedust.api.hook.ScreenClosing;
import io.stainedust.api.hook.ScreenExclusionAreas;
import io.stainedust.api.hook.ScreenFilesDropped;
import io.stainedust.api.hook.ScreenInitPost;
import io.stainedust.api.hook.ScreenInitPre;
import io.stainedust.api.hook.ScreenMouseButtonPressedPost;
import io.stainedust.api.hook.ScreenMouseButtonReleasedPost;
import io.stainedust.api.hook.ScreenMouseDraggedPost;
import io.stainedust.api.hook.ScreenMouseScrolledPost;
import io.stainedust.api.hook.ScreenKeyPressedPost;
import io.stainedust.api.hook.ScreenKeyReleasedPost;
import io.stainedust.api.hook.ScreenCharTypedPost;
import io.stainedust.api.hook.ScreenKeyPressedPre;
import io.stainedust.api.hook.ScreenKeyReleasedPre;
import io.stainedust.api.hook.ScreenMouseButtonPressedPre;
import io.stainedust.api.hook.ScreenMouseButtonReleasedPre;
import io.stainedust.api.hook.ScreenMouseDraggedPre;
import io.stainedust.api.hook.ScreenMouseMovedPre;
import io.stainedust.api.hook.ScreenMouseScrolledPre;
import io.stainedust.api.hook.ScreenOpening;
import io.stainedust.api.hook.ScreenPointerMotion;
import io.stainedust.api.hook.ScreenPreeditPre;
import io.stainedust.api.hook.ScreenPreeditPost;
import io.stainedust.api.hook.ScreenRenderInventoryMobEffects;
import io.stainedust.api.hook.ScreenRenderPost;
import io.stainedust.api.hook.ScreenRenderPre;
import io.stainedust.api.hook.ScreenRenderBackground;
import io.stainedust.api.hook.ScreenRenderForeground;
import io.stainedust.api.hook.ScreenRoom;
import io.stainedust.api.hook.ScreenTransparentBackground;
import io.stainedust.api.hook.Screenshot;
import io.stainedust.api.hook.SculkBloom;
import io.stainedust.api.hook.SectionVisibility;
import io.stainedust.api.hook.ServerAboutToStart;
import io.stainedust.api.hook.ServerChat;
import io.stainedust.api.hook.ServerLevelEvent;
import io.stainedust.api.hook.ServerStarted;
import io.stainedust.api.hook.ServerStarting;
import io.stainedust.api.hook.ServerStopped;
import io.stainedust.api.hook.ServerStopping;
import io.stainedust.api.hook.ServerTick;
import io.stainedust.api.hook.ServerTickRateChanged;
import io.stainedust.api.hook.SetPlacedBy;
import io.stainedust.api.hook.SettingChanged;
import io.stainedust.api.hook.ShaderParams;
import io.stainedust.api.hook.ShouldApplyEffectTickThisTick;
import io.stainedust.api.hook.ShouldCauseBlockBreakReset;
import io.stainedust.api.hook.ShouldCauseReequipAnimation;
import io.stainedust.api.hook.ShouldCheckWeakPower;
import io.stainedust.api.hook.ShouldDisplayFluidOverlay;
import io.stainedust.api.hook.ShouldHideAdjacentFluidFace;
import io.stainedust.api.hook.ShouldRedstoneWireConnectTo;
import io.stainedust.api.hook.SleepFinishedTime;
import io.stainedust.api.hook.SleepSkipNight;
import io.stainedust.api.hook.SleepStatusAnnounce;
import io.stainedust.api.hook.SleepersNeeded;
import io.stainedust.api.hook.SmokeSource;
import io.stainedust.api.hook.PlaySound;
import io.stainedust.api.hook.PlaySoundSource;
import io.stainedust.api.hook.PlayStreamingSource;
import io.stainedust.api.hook.SoundEngineLoad;
import io.stainedust.api.hook.SoundPlay;
import io.stainedust.api.hook.SoundType;
import io.stainedust.api.hook.SpawnChange;
import io.stainedust.api.hook.SpawnClusterSize;
import io.stainedust.api.hook.SpawnerActive;
import io.stainedust.api.hook.SpongeAbsorb;
import io.stainedust.api.hook.SpreadPlayersTeleport;
import io.stainedust.api.hook.SignChanged;
import io.stainedust.api.hook.StandaloneModels;
import io.stainedust.api.hook.StateAtViewpoint;
import io.stainedust.api.hook.StateForPlacement;
import io.stainedust.api.hook.StatefulBlockEntity;
import io.stainedust.api.hook.StepOn;
import io.stainedust.api.hook.WorldDrawContext;
import io.stainedust.api.hook.SubmitCustomGeometry;
import io.stainedust.api.hook.SubstituteInlineImages;
import io.stainedust.api.hook.SupportsEnchantment;
import io.stainedust.api.hook.SweepAttack;
import io.stainedust.api.hook.TabComplete;
import io.stainedust.api.hook.TagsUpdated;
import io.stainedust.api.hook.TargetHit;
import io.stainedust.api.hook.TeleportCommand;
import io.stainedust.api.hook.TextureAtlasStitched;
import io.stainedust.api.hook.TickBlock;
import io.stainedust.api.hook.TickTargetMillis;
import io.stainedust.api.hook.TickWeatherEffects;
import io.stainedust.api.hook.TimeSkip;
import io.stainedust.api.hook.TntPrimed;
import io.stainedust.api.hook.ToastAdd;
import io.stainedust.api.hook.ToolModifiedState;
import io.stainedust.api.hook.Tooltip;
import io.stainedust.api.hook.TooltipImage;
import io.stainedust.api.hook.TradeSelect;
import io.stainedust.api.hook.TradeWithVillager;
import io.stainedust.api.hook.UseAnimation;
import io.stainedust.api.hook.UseDuration;
import io.stainedust.api.hook.UseOn;
import io.stainedust.api.hook.UseItem;
import io.stainedust.api.hook.UseItemOnBlock;
import io.stainedust.api.hook.VanillaGameEvent;
import io.stainedust.api.hook.VaultChangeState;
import io.stainedust.api.hook.VaultLoot;
import io.stainedust.api.hook.VehicleCreate;
import io.stainedust.api.hook.VehicleDamage;
import io.stainedust.api.hook.VehicleDestroy;
import io.stainedust.api.hook.VehicleMoved;
import io.stainedust.api.hook.ViewedLevelSound;
import io.stainedust.api.hook.Visuals;
import io.stainedust.api.hook.WeakChanges;
import io.stainedust.api.hook.WeatherChange;
import io.stainedust.api.hook.WhitelistStateUpdate;
import io.stainedust.api.hook.WindBurst;
import io.stainedust.api.hook.WindowResize;
import io.stainedust.api.hook.WorldBorder;
import io.stainedust.api.hook.WorldBorderBoundsChangeFinish;
import io.stainedust.api.hook.WorldBorderBoundsChanged;
import io.stainedust.api.hook.WorldBorderCenterChanged;
import io.stainedust.api.hook.WorldDrawn;
import io.stainedust.api.hook.WorldSaveStart;
import io.stainedust.api.hook.WorldSaved;
import io.stainedust.api.hook.WorldSeed;
import io.stainedust.api.hook.WorldViewDrawn;
import io.stainedust.api.hook.WorldViews;
import io.stainedust.api.hook.XpOrbTargeting;
import io.stainedust.api.hook.XpRepairRatio;

/** Registro de todos os ganchos (hooks) da API DUSH. */
public final class Hooks {
    private Hooks() {}
    /** `AddAttributeTooltipsEvent`: the lines that follow a stack's attribute lines (`ItemStack.addAttribut */
    public static final Class<AddAttributeTooltips> ADDATTRIBUTETOOLTIPS = AddAttributeTooltips.class;
    /** Register client asset reload listeners before a reload stages its assets (NeoForge's `AddClientReloa */
    public static final Class<AddClientReloadListeners> ADDCLIENTRELOADLISTENERS = AddClientReloadListeners.class;
    /** Asked on the client before a non-air state's destruction debris. `state` is the destroyed state, not */
    public static final Class<AddDestroyEffects> ADDDESTROYEFFECTS = AddDestroyEffects.class;
    /** Asked on the client for the non-air, visible block being hit, after its optional hit sound and befor */
    public static final Class<AddHitEffects> ADDHITEFFECTS = AddHitEffects.class;
    /** Add discoverable resource or data packs before a repository selects its packs (`AddPackFindersEvent` */
    public static final Class<AddPackFinders> ADDPACKFINDERS = AddPackFinders.class;
    /** Extra geometry in chunk section meshes (NeoForge's `AddSectionGeometryEvent`): `register(renderer)`  */
    public static final Class<Add> ADD = Add.class;
    /**  */
    public static final Class<AddSectionGeometry> ADDSECTIONGEOMETRY = AddSectionGeometry.class;
    /** Register server data reload listeners after packs are selected. The [`ReloadContext`] gives registry */
    public static final Class<AddServerReloadListeners> ADDSERVERRELOADLISTENERS = AddServerReloadListeners.class;
    /** The optional contribution of the neighbour `event.state` at `event.pos` (`IBlockExtension.getAdjacen */
    public static final Class<AdjacentBlockPathType> ADJACENTBLOCKPATHTYPE = AdjacentBlockPathType.class;
    /** `Block.affectNeighborsAfterRemoval` for a mod's block: an authoritative server removed the block `st */
    public static final Class<AffectNeighborsAfterRemoval> AFFECTNEIGHBORSAFTERREMOVAL = AffectNeighborsAfterRemoval.class;
    /** A tree's `alter_ground` decorator (`AlterGroundDecorator.place`, the podzol under a big spruce) is a */
    public static final Class<AlterGround> ALTERGROUND = AlterGround.class;
    /** `BlockState.getAnalogOutputSignal`: the signal a comparator reads from the block `state` at `pos`, ` */
    public static final Class<AnalogOutput> ANALOGOUTPUT = AnalogOutput.class;
    /** The player `tamer` (UUID) and `tamer_entity_id` is about to tame the mob `entity` of `kind` (`Animal */
    public static final Class<AnimalTame> ANIMALTAME = AnimalTame.class;
    /** A client's random display tick of the block `state` at `pos` (`Block.animateTick`): `ClientLevel.ani */
    public static final Class<AnimateTick> ANIMATETICK = AnimateTick.class;
    /** A player took an anvil's result at `pos` and the levels, inputs and anvil wear are done (`AnvilCraft */
    public static final Class<AnvilCraftPost> ANVILCRAFTPOST = AnvilCraftPost.class;
    /** A player took an anvil's result at `pos` (`AnvilCraftEvent.Pre`, matching NeoForge `AnvilMenu.onTake */
    public static final Class<AnvilCraftPre> ANVILCRAFTPRE = AnvilCraftPre.class;
    /** An anvil at `pos` took damage, changing its block from `from` to `to`. `to` is air when the anvil br */
    public static final Class<AnvilDamaged> ANVILDAMAGED = AnvilDamaged.class;
    /** An anvil at `pos` made vanilla's result with a left input, for `player` (UUID) and `player_entity_id */
    public static final Class<AnvilUpdate> ANVILUPDATE = AnvilUpdate.class;
    /** NeoForge's `IItemExtension.applyEnchantments`: the enchanting table applies `enchantments`, the list */
    public static final Class<ApplyEnchantments> APPLYENCHANTMENTS = ApplyEnchantments.class;
    /** Apply a registered pose (`HumanoidModel.ArmPose`'s transformer). Asked only for a selected registere */
    public static final Class<ArmPoseTransform> ARMPOSETRANSFORM = ArmPoseTransform.class;
    /** Armor is about to take durability damage from a hit (NeoForge's `ArmorHurtEvent`, vanilla's `LivingE */
    public static final Class<ArmorHurt> ARMORHURT = ArmorHurt.class;
    /** A player takes an item from an armor stand or puts one on it (`ArmorStand.interactAt`, after the sta */
    public static final Class<ArmorStandManipulate> ARMORSTANDMANIPULATE = ArmorStandManipulate.class;
    /** NeoForge's `ArrowLooseEvent`: an armed bow is released or a player fires a loaded crossbow. Cancel o */
    public static final Class<ArrowLoose> ARROWLOOSE = ArrowLoose.class;
    /** A player is about to nock `bow` with `hand` (`BowItem.use`, NeoForge's `ArrowNockEvent`): `has_ammo` */
    public static final Class<ArrowNock> ARROWNOCK = ArrowNock.class;
    /** A player attacks the entity `entity` (`Entity.getId`) of type `kind` (`minecraft:item_frame`, `minec */
    public static final Class<AttackEntity> ATTACKENTITY = AttackEntity.class;
    /** Two animals bred and the baby they made (if any) is about to join the world (NeoForge's `BabyEntityS */
    public static final Class<BabyEntitySpawn> BABYENTITYSPAWN = BabyEntitySpawn.class;
    /** The colour the block `state` at `pos` gives the beam of the beacon at `beacon_pos` (`IBlockExtension */
    public static final Class<BeaconColorMultiplier> BEACONCOLORMULTIPLIER = BeaconColorMultiplier.class;
    /** A beacon at `pos` activated or deactivated after its beam was checked. `active` says whether it now  */
    public static final Class<BeaconStateChange> BEACONSTATECHANGE = BeaconStateChange.class;
    /** On an authoritative server, a bell at `pos` is about to ring. Set `cancel` to stop the ring and its  */
    public static final Class<BellRing> BELLRING = BellRing.class;
    /** Change the colours of `biome` (`minecraft:plains`) on this client: the grass, foliage (leaves, vines */
    public static final Class<BiomeColors> BIOMECOLORS = BiomeColors.class;
    /** A server guest's block-breaking animation changed to `progress` at `pos` (0 through 9). */
    public static final Class<BlockBreakProgressUpdate> BLOCKBREAKPROGRESSUPDATE = BlockBreakProgressUpdate.class;
    /** On an authoritative server, fire is about to burn the block at `pos` away. Set `cancel` to keep that */
    public static final Class<BlockBurn> BLOCKBURN = BlockBurn.class;
    /** An authoritative server committed a changed state through `Level.setBlock`. The world contains `new` */
    public static final Class<BlockChanged> BLOCKCHANGED = BlockChanged.class;
    /**  */
    public static final Class<BlockCloneItem> BLOCKCLONEITEM = BlockCloneItem.class;
    /** A block finished cooking `item` into `result` at `pos`. */
    public static final Class<BlockCook> BLOCKCOOK = BlockCook.class;
    /** A server player stopped digging `pos` before the block broke, after the server cleared the dig and s */
    public static final Class<BlockDamageAbort> BLOCKDAMAGEABORT = BlockDamageAbort.class;
    /** A dispenser equipped `item` on the first eligible `target` in front of its block at `pos`. `target`  */
    public static final Class<BlockDispenseArmor> BLOCKDISPENSEARMOR = BlockDispenseArmor.class;
    /** NeoForge's `BlockDropsEvent`: `Block.dropResources` has prepared the item entities but has not joine */
    public static final Class<BlockDrops> BLOCKDROPS = BlockDrops.class;
    /** Initial saved data for a declared block entity (`EntityBlock.newBlockEntity`), fired inside the writ */
    public static final Class<BlockEntity> BLOCKENTITY = BlockEntity.class;
    /** A client tick of this client's copy of the mod block entity (`ClientLevel.tickBlockEntities`), when  */
    public static final Class<BlockEntityClientTick> BLOCKENTITYCLIENTTICK = BlockEntityClientTick.class;
    /** The synchronized `tag` has been merged into this client's block entity. `source` distinguishes chunk */
    public static final Class<BlockEntityDataReceived> BLOCKENTITYDATARECEIVED = BlockEntityDataReceived.class;
    /** The engine applied saved data to this mod block entity on the logical server (`BlockEntity.loadAddit */
    public static final Class<BlockEntityLoadAdditional> BLOCKENTITYLOADADDITIONAL = BlockEntityLoadAdditional.class;
    /** The mod block entity has been added to its level, with saved data already applied, before its first  */
    public static final Class<BlockEntityOnLoad> BLOCKENTITYONLOAD = BlockEntityOnLoad.class;
    /** Where the mod block entity at `pos` draws, for culling (NeoForge's `getRenderBoundingBox`): `bounds` */
    public static final Class<BlockEntityRenderBoundingBox> BLOCKENTITYRENDERBOUNDINGBOX = BlockEntityRenderBoundingBox.class;
    /** Write live mod state into `tag`, a copy of the instance's stored payload (`BlockEntity.saveAdditiona */
    public static final Class<BlockEntitySaveAdditional> BLOCKENTITYSAVEADDITIONAL = BlockEntitySaveAdditional.class;
    /** Draw the mod block entity at `pos`, of block `block` (`mymod:machine`), on this client: once a frame */
    public static final Class<BlockEntitySubmit> BLOCKENTITYSUBMIT = BlockEntitySubmit.class;
    /** A server tick of a resident mod block entity of your registered `kind`. The game skips the callback  */
    public static final Class<BlockEntityTick> BLOCKENTITYTICK = BlockEntityTick.class;
    /** Extend existing types' valid blocks (NeoForge `BlockEntityTypeAddBlocksEvent`). Fired after content  */
    public static final Class<BlockEntityTypeAddBlocks> BLOCKENTITYTYPEADDBLOCKS = BlockEntityTypeAddBlocks.class;
    /** What clients get of the block entity at `pos` when its `id` is yours (`BlockEntity.getUpdateTag`): s */
    public static final Class<BlockEntityUpdateTag> BLOCKENTITYUPDATETAG = BlockEntityUpdateTag.class;
    /** How far from the camera the mod block entity of block `block` draws, in blocks (vanilla's `BlockEnti */
    public static final Class<BlockEntityViewDistance> BLOCKENTITYVIEWDISTANCE = BlockEntityViewDistance.class;
    /**  */
    public static final Class<BlockExtraModels> BLOCKEXTRAMODELS = BlockExtraModels.class;
    /** The jump factor of a block state this part is attached to (`Block.getJumpFactor`, which `Entity.getB */
    public static final Class<BlockJumpFactor> BLOCKJUMPFACTOR = BlockJumpFactor.class;
    /** The speed factor of a block state this part is attached to (`Block.getSpeedFactor`, which `Entity.ge */
    public static final Class<BlockSpeedFactor> BLOCKSPEEDFACTOR = BlockSpeedFactor.class;
    /** A block at `pos` is about to fade from `from` to `to` because of melting or coral death. Set `cancel */
    public static final Class<BlockFade> BLOCKFADE = BlockFade.class;
    /** A dispenser at `pos` failed to dispense `item`. Server-side. */
    public static final Class<BlockFailedDispense> BLOCKFAILEDDISPENSE = BlockFailedDispense.class;
    /** Precipitation is about to form ice or place or thicken snow at `pos`. `from` and `to` are block stat */
    public static final Class<BlockForm> BLOCKFORM = BlockForm.class;
    /** A sapling, azalea, mushroom or fungus at `pos` is about to grow into the configured `feature`, `None */
    public static final Class<BlockGrowFeature> BLOCKGROWFEATURE = BlockGrowFeature.class;
    /** Before an eligible targeted block's selection outline is built. Cancel skips only the default block  */
    public static final Class<BlockHighlight> BLOCKHIGHLIGHT = BlockHighlight.class;
    /** On an authoritative server, fire is about to be placed at `pos` by flint and steel, a fire charge, l */
    public static final Class<BlockIgnite> BLOCKIGNITE = BlockIgnite.class;
    /** Whether the player `player` (by UUID) may reach the block at `pos`: vanilla's `Player.isWithinBlockI */
    public static final Class<BlockInteractionRange> BLOCKINTERACTIONRANGE = BlockInteractionRange.class;
    /** An entity landed on a block state this part is attached to (`Block.fallOn`), after falling `event.di */
    public static final Class<FallOn> FALLON = FallOn.class;
    /** An entity bounced off a block state this part is attached to (`Block.bounceOn`). `event.fall_distanc */
    public static final Class<BounceOn> BOUNCEON = BounceOn.class;
    /** A guest's block inventory lock check at `pos`. `locked` is the vanilla result and may be changed. Th */
    public static final Class<BlockLockCheck> BLOCKLOCKCHECK = BlockLockCheck.class;
    /** A block of `state` was just written into the level on an authoritative server (`BlockBehaviour.onPla */
    public static final Class<OnPlace> ONPLACE = OnPlace.class;
    /** The optional classification of `event.state` at `event.pos` (`IBlockExtension.getBlockPathType`). As */
    public static final Class<BlockPathType> BLOCKPATHTYPE = BlockPathType.class;
    /** A sculk sensor or shrieker received a vibration for `event` at `pos`. Set `cancel` to suppress its r */
    public static final Class<BlockReceiveGame> BLOCKRECEIVEGAME = BlockReceiveGame.class;
    /** Hides a block state from the mesher: set `event.hidden` and the state draws nothing, as if its block */
    public static final Class<BlockRenderVisibility> BLOCKRENDERVISIBILITY = BlockRenderVisibility.class;
    /** A dispenser sheared `entity` of kind `kind` at the block in front of its own block at `pos`, after t */
    public static final Class<BlockShearEntity> BLOCKSHEARENTITY = BlockShearEntity.class;
    /** The redstone signal the block `state` at `pos` gives on its `face`, the side that touches the block  */
    public static final Class<BlockSignal> BLOCKSIGNAL = BlockSignal.class;
    /** On an authoritative server, a fluid flows or fire spreads from `from` into `to` (`kind` is `fluid` o */
    public static final Class<BlockSpread> BLOCKSPREAD = BlockSpread.class;
    /** Whether the block state this part is attached to counts as a slime block to a piston (`IBlockExtensi */
    public static final Class<IsSlimeBlock> ISSLIMEBLOCK = IsSlimeBlock.class;
    /** Whether the block state this part is attached to is sticky to a piston (`IBlockExtension.isStickyBlo */
    public static final Class<IsStickyBlock> ISSTICKYBLOCK = IsStickyBlock.class;
    /** Whether the block state this part is attached to sticks to `other`, the state beside it (`IBlockExte */
    public static final Class<CanStickTo> CANSTICKTO = CanStickTo.class;
    /** A tool is about to transform a block. Cancel or replace the final state; `None` suppresses the trans */
    public static final Class<BlockToolModification> BLOCKTOOLMODIFICATION = BlockToolModification.class;
    /** `BlockBehaviour.useItemOn`: the block's own behaviour, with the held item, on either hand and both l */
    public static final Class<UseItemOn> USEITEMON = UseItemOn.class;
    /** `BlockBehaviour.useWithoutItem`: the captured state's empty-hand method, on the main hand of either  */
    public static final Class<UseWithoutItem> USEWITHOUTITEM = UseWithoutItem.class;
    /** Declare blocks in code once at startup on each side, before resources load. Pass each `mod_api::Bloc */
    public static final Class<Blocks> BLOCKS = Blocks.class;
    /** `BonemealEvent`: bone meal from `stack` used on the block `state` at `pos` (`BoneMealItem.growCrop`) */
    public static final Class<Bonemeal> BONEMEAL = Bonemeal.class;
    /**  */
    public static final Class<BossBar> BOSSBAR = BossBar.class;
    /** A simulating entity's downward block collision asks for the contacted state's restitution (`IBlockEx */
    public static final Class<BounceRestitution> BOUNCERESTITUTION = BounceRestitution.class;
    /** A player attempts to break the block `state` at `pos`, air included: where `ServerPlayerGameMode.des */
    public static final Class<BreakBlock> BREAKBLOCK = BreakBlock.class;
    /** When a crack is set or changes stage, supply additional positions drawn at that same stage. Only par */
    public static final Class<BreakProgressPositions> BREAKPROGRESSPOSITIONS = BreakProgressPositions.class;
    /** A brewing stand at `pos` consumed `fuel` and gained brewing fuel. Server-side. */
    public static final Class<BrewingFuel> BREWINGFUEL = BrewingFuel.class;
    /** A brewing stand at `pos` began brewing `ingredient`, after fuel and the timer were set. Server-side. */
    public static final Class<BrewingStart> BREWINGSTART = BrewingStart.class;
    /** A server broadcast line is about to be logged and sent. Change `line` or set `cancel` to drop it. */
    public static final Class<BroadcastMessage> BROADCASTMESSAGE = BroadcastMessage.class;
    /** A server player empties a bucket at `pos` (`fluid`: `minecraft:water`, `minecraft:lava`, `minecraft: */
    public static final Class<BucketEmpty> BUCKETEMPTY = BucketEmpty.class;
    /** Edit a creative mode tab's ordered parent and search lists after its generator and before feature-fl */
    public static final Class<BuildCreativeModeTabContents> BUILDCREATIVEMODETABCONTENTS = BuildCreativeModeTabContents.class;
    /** The mouse sensitivity and cinematic camera option a grabbed player's mouse turn reads this frame (`M */
    public static final Class<CalculatePlayerTurn> CALCULATEPLAYERTURN = CalculatePlayerTurn.class;
    /** Final scaled third-person camera distance, before visual-shape collision clipping. `entity` includes */
    public static final Class<CameraDistance> CAMERADISTANCE = CameraDistance.class;
    /** Render-only world-space camera position after `Camera.alignWithEntity` places the camera (`Camera.se */
    public static final Class<CameraPosition> CAMERAPOSITION = CameraPosition.class;
    /**  */
    public static final Class<CameraReadNote0> CAMERAREADNOTE0 = CameraReadNote0.class;
    /** Override the client view's submersion. Camera fluid reads (`Camera.getFluidInCamera`) start with the */
    public static final Class<CameraSubmersion> CAMERASUBMERSION = CameraSubmersion.class;
    /** `key.togglePerspective` (F5) is cycling the window's camera type (`Minecraft.handleKeybinds` calling */
    public static final Class<CameraTypeCycle> CAMERATYPECYCLE = CameraTypeCycle.class;
    /** An item was placed on a campfire at `pos` and began cooking. */
    public static final Class<CampfireStart> CAMPFIRESTART = CampfireStart.class;
    /** On an authoritative server, whether the block `state` at `pos` lets the fence, wall, or iron bars or */
    public static final Class<CanBeConnectedTo> CANBECONNECTEDTO = CanBeConnectedTo.class;
    /** Whether `fluid` at `fluid_pos` waters the farmland this part is attached to, the block `state` at `p */
    public static final Class<CanBeHydrated> CANBEHYDRATED = CanBeHydrated.class;
    /** `CanContinueSleepingEvent`: a sleeping living entity's check that it may go on sleeping, run each ti */
    public static final Class<CanContinueSleeping> CANCONTINUESLEEPING = CanContinueSleeping.class;
    /** NeoForge's `IItemExtension.canContinueUsing`: does the use of `stack`, the stack it began with (vani */
    public static final Class<CanContinueUsing> CANCONTINUEUSING = CanContinueUsing.class;
    /** On an authoritative server, whether the block `state` at `pos`, destroyed by `explosion`, drops (`IB */
    public static final Class<CanDropFromExplosion> CANDROPFROMEXPLOSION = CanDropFromExplosion.class;
    /** `Player.canEat`, from `Consumable.canConsume` when eating starts and block interaction eligibility f */
    public static final Class<CanEat> CANEAT = CanEat.class;
    /** On an authoritative server, whether `entity` may destroy the block `state` at `pos` (`IBlockExtensio */
    public static final Class<CanEntityDestroy> CANENTITYDESTROY = CanEntityDestroy.class;
    /** NeoForge's `IItemExtension.canEquip`: may `stack` go into the equipment slot `slot` of the living en */
    public static final Class<CanEquip> CANEQUIP = CanEquip.class;
    /** NeoForge's `IItemExtension.canFitInsideContainerItems`: may `stack` go inside an item that holds ite */
    public static final Class<CanFitInsideContainerItems> CANFITINSIDECONTAINERITEMS = CanFitInsideContainerItems.class;
    /** NeoForge's `IItemExtension.canGrindstoneRepair`: does the grindstone repair `stack` as it repairs a  */
    public static final Class<CanGrindstoneRepair> CANGRINDSTONEREPAIR = CanGrindstoneRepair.class;
    /** Whether the player `player`'s tool harvests the block `state` at `pos` (`IBlockExtension.canHarvestB */
    public static final Class<CanHarvestBlock> CANHARVESTBLOCK = CanHarvestBlock.class;
    /** NeoForge's `IItemExtension.canPerformAction`: can `stack` perform the item ability `ability`, a plai */
    public static final Class<CanPerformAction> CANPERFORMACTION = CanPerformAction.class;
    /** `Container.canPlaceItem`: whether `slot` of this mod block entity's container admits the offered non */
    public static final Class<CanPlaceItem> CANPLACEITEM = CanPlaceItem.class;
    /** `LiquidBlockContainer.canPlaceLiquid`: may the block at `pos` take `fluid`? The first answering `Blo */
    public static final Class<CanPlaceLiquid> CANPLACELIQUID = CanPlaceLiquid.class;
    /** A server player tries to sleep in the bed whose head is at `pos` (NeoForge's `CanPlayerSleepEvent`,  */
    public static final Class<CanPlayerSleep> CANPLAYERSLEEP = CanPlayerSleep.class;
    /** Whether this candidate counts normally in the client's ordinary entity pick despite sharing the came */
    public static final Class<CanRiderInteract> CANRIDERINTERACT = CanRiderInteract.class;
    /** Replace `IEntityExtension.canStartSwimming` for the player being simulated. `Entry` is asked of a sp */
    public static final Class<CanStartSwimming> CANSTARTSWIMMING = CanStartSwimming.class;
    /** `BlockState.canSurvive` for `state` at `pos` (`BlockBehaviour.canSurvive`), before the block answers */
    public static final Class<CanSurvive> CANSURVIVE = CanSurvive.class;
    /** `IBlockExtension.canSustainPlant` for the soil `ground` at `ground_pos` and the plant `state` above  */
    public static final Class<CanSustainPlant> CANSUSTAINPLANT = CanSustainPlant.class;
    /** `WorldlyContainer.canTakeItemThroughFace`: whether the nonempty `stack` in `slot` of this mod block  */
    public static final Class<CanTakeItemThroughFace> CANTAKEITEMTHROUGHFACE = CanTakeItemThroughFace.class;
    /** Filters one public delivery: a player's line after `server_chat` let it through, or `/say` or `/me`  */
    public static final Class<ChatRecipient> CHATRECIPIENT = ChatRecipient.class;
    /** `chat_suggestion_applied(original, start, end, suggestion, input)` reports a chat completion after T */
    public static final Class<ChatSuggestionApplied> CHATSUGGESTIONAPPLIED = ChatSuggestionApplied.class;
    /** The disk record's attachments have decoded, before the chunk is published. Runs on the owning server */
    public static final Class<ChunkDataLoad> CHUNKDATALOAD = ChunkDataLoad.class;
    /** A chunk snapshot has been captured on the owning server thread, before background encoding. The call */
    public static final Class<ChunkDataSave> CHUNKDATASAVE = ChunkDataSave.class;
    /** Chunk `chunk` (`[x, z]`, in chunks) of `dimension` came into the world (NeoForge's `ChunkEvent.Load` */
    public static final Class<ChunkLoad> CHUNKLOAD = ChunkLoad.class;
    /**  */
    public static final Class<ChunkRefsNote0> CHUNKREFSNOTE0 = ChunkRefsNote0.class;
    /** `chunk`'s ticket level went from `old` to `new` (NeoForge's `ChunkTicketLevelUpdatedEvent`, from `Ch */
    public static final Class<ChunkTicketLevelUpdated> CHUNKTICKETLEVELUPDATED = ChunkTicketLevelUpdated.class;
    /** Chunk `chunk` of `dimension` left the world (NeoForge's `ChunkEvent.Unload`), including eviction of  */
    public static final Class<ChunkUnload> CHUNKUNLOAD = ChunkUnload.class;
    /** `player` started watching `chunk` (NeoForge's `ChunkWatchEvent.Watch`): the chunk came into their vi */
    public static final Class<ChunkWatch> CHUNKWATCH = ChunkWatch.class;
    /** `chunk`'s packet went to `player` (NeoForge's `ChunkWatchEvent.Sent`, at the end of `PlayerChunkSend */
    public static final Class<ChunkSent> CHUNKSENT = ChunkSent.class;
    /** `player` stopped watching `chunk` (NeoForge's `ChunkWatchEvent.UnWatch`, `ChunkMap.dropChunk`): it l */
    public static final Class<ChunkUnwatch> CHUNKUNWATCH = ChunkUnwatch.class;
    /** Before a client's ordinary melee click attacks entities (not a spear jab), after the interaction-key */
    public static final Class<ClientAttackTarget> CLIENTATTACKTARGET = ClientAttackTarget.class;
    /** The block at `pos` in `dimension` went from `old` to `new` in this client's level (vanilla's `Level. */
    public static final Class<ClientBlockChanged> CLIENTBLOCKCHANGED = ClientBlockChanged.class;
    /** The client level of `dimension` was told that `breaker` (an entity id) cracked the block at `pos` to */
    public static final Class<ClientBreakProgress> CLIENTBREAKPROGRESS = ClientBreakProgress.class;
    /** NeoForge's `ClientChatEvent`: the play listener is about to send a chat message, from the chat box o */
    public static final Class<ClientChat> CLIENTCHAT = ClientChat.class;
    /** NeoForge's `ClientChatReceivedEvent`: a chat line from the server is about to show, once Chat Delay  */
    public static final Class<ClientChatReceived> CLIENTCHATRECEIVED = ClientChatReceived.class;
    /** Chunk `chunk` (`[x, z]`, in chunks) of `dimension` came into this client's level from the server (Ne */
    public static final Class<ClientChunkLoad> CLIENTCHUNKLOAD = ClientChunkLoad.class;
    /** Chunk `chunk` (`[x, z]`, in chunks) of `dimension` is leaving this client's level (NeoForge's `Chunk */
    public static final Class<ClientChunkUnload> CLIENTCHUNKUNLOAD = ClientChunkUnload.class;
    /**  */
    public static final Class<ClientFireworks> CLIENTFIREWORKS = ClientFireworks.class;
    /**  */
    public static final Class<WindowFocused> WINDOWFOCUSED = WindowFocused.class;
    /** Choose what the client reports to the server at initial configuration (`ClientHandshakePacketListene */
    public static final Class<ClientIdentity> CLIENTIDENTITY = ClientIdentity.class;
    /** NeoForge's `ClientInformationUpdatedEvent`: a server player's client sent new client information (la */
    public static final Class<ClientInformationUpdated> CLIENTINFORMATIONUPDATED = ClientInformationUpdated.class;
    /**  */
    public static final Class<InputOptions> INPUTOPTIONS = InputOptions.class;
    /** The client made a new level for `dimension` (NeoForge's `LevelEvent.Load` from the `ClientLevel` con */
    public static final Class<ClientLevelLoad> CLIENTLEVELLOAD = ClientLevelLoad.class;
    /** The client is dropping its level for `dimension` (`LevelEvent.Unload` from `Minecraft.setLevel`, `cl */
    public static final Class<ClientLevelUnload> CLIENTLEVELUNLOAD = ClientLevelUnload.class;
    /** Veto a predicted client dig after the interaction mapping and vanilla eligibility checks. Auto-tool  */
    public static final Class<ClientMiningPredict> CLIENTMININGPREDICT = ClientMiningPredict.class;
    /**  */
    public static final Class<ClientOptionsNote0> CLIENTOPTIONSNOTE0 = ClientOptionsNote0.class;
    /** A play packet from the server reached the window's game, decoded, just before the game handles it (` */
    public static final Class<ClientPacket> CLIENTPACKET = ClientPacket.class;
    /** A play packet the window's game is about to send to the server (`Connection.send`): every packet of  */
    public static final Class<ClientPacketSend> CLIENTPACKETSEND = ClientPacketSend.class;
    /** A particle is about to enter this client's world (`ClientLevel.doAddParticle`): every one, whether t */
    public static final Class<ClientParticleAdd> CLIENTPARTICLEADD = ClientParticleAdd.class;
    /**  */
    public static final Class<ClientParticles> CLIENTPARTICLES = ClientParticles.class;
    /** NeoForge's `ClientPauseChangeEvent.Pre`: cancel a proposed pause change. */
    public static final Class<ClientPauseChangePre> CLIENTPAUSECHANGEPRE = ClientPauseChangePre.class;
    /** NeoForge's `ClientPauseChangeEvent.Post`: the pause state changed. */
    public static final Class<ClientPauseChangePost> CLIENTPAUSECHANGEPOST = ClientPauseChangePost.class;
    /** Whenever vanilla picks: once per client tick at `partial_tick = 1.0`, after the game mode tick and b */
    public static final Class<ClientPick> CLIENTPICK = ClientPick.class;
    /** NeoForge's `ClientPlayerChangeGameTypeEvent`: observe any `PlayerInfo` game type change before the n */
    public static final Class<ClientPlayerChangeGameType> CLIENTPLAYERCHANGEGAMETYPE = ClientPlayerChangeGameType.class;
    /** After the client replaces its player on respawn or dimension change (NeoForge's `ClientPlayerNetwork */
    public static final Class<ClientPlayerClone> CLIENTPLAYERCLONE = ClientPlayerClone.class;
    /** The client accepted a play login and initialized its level and player identity (NeoForge's `ClientPl */
    public static final Class<ClientPlayerLoggingIn> CLIENTPLAYERLOGGINGIN = ClientPlayerLoggingIn.class;
    /** Before client disconnect teardown (`Minecraft.disconnect`, NeoForge's `ClientPlayerNetworkEvent.Logg */
    public static final Class<ClientPlayerLoggingOut> CLIENTPLAYERLOGGINGOUT = ClientPlayerLoggingOut.class;
    /** Render-thread notification after a resource-pack reload has applied successfully. Atlas, models, ren */
    public static final Class<ClientResourcesReloaded> CLIENTRESOURCESRELOADED = ClientResourcesReloaded.class;
    /** The normal menu blur request, before finite/range validation. None disables it. */
    public static final Class<MenuBackground> MENUBACKGROUND = MenuBackground.class;
    /**  */
    public static final Class<ClientServer> CLIENTSERVER = ClientServer.class;
    /** NeoForge's `FMLClientSetupEvent`: the client has started. It fires once per game process, on the ren */
    public static final Class<ClientSetup> CLIENTSETUP = ClientSetup.class;
    /** The client has finished shutting down, after `client_stopping`. Fires once on the render thread for  */
    public static final Class<ClientStopped> CLIENTSTOPPED = ClientStopped.class;
    /** The client is closing: it fires once per game process, on the render thread, when the game shuts dow */
    public static final Class<ClientStopping> CLIENTSTOPPING = ClientStopping.class;
    /** This client heard that `collector` picked up `collected` (vanilla's `ClientPacketListener.handleTake */
    public static final Class<ClientTakeItemEntity> CLIENTTAKEITEMENTITY = ClientTakeItemEntity.class;
    /** Once every client tick, paused or not and on the title screen too, after the window's tick ran (NeoF */
    public static final Class<ClientTickPost> CLIENTTICKPOST = ClientTickPost.class;
    /** Once every client tick, paused or not and on the title screen too, before the window's tick runs (Ne */
    public static final Class<ClientTickPre> CLIENTTICKPRE = ClientTickPre.class;
    /** `IBlockExtension.getCloneItemStack`, asked by `ServerGamePacketListenerImpl.handlePickItemFromBlock` */
    public static final Class<CloneItemStack> CLONEITEMSTACK = CloneItemStack.class;
    /** The collision shape of the block state `state` at `pos` is being read for the collision query `query */
    public static final Class<CollisionShape> COLLISIONSHAPE = CollisionShape.class;
    /** An authoritative server is about to compute the state the block `state` at `pos` takes now that its  */
    public static final Class<UpdateShape> UPDATESHAPE = UpdateShape.class;
    /** `GuiGraphicsExtractor.componentHoverEffect`: the hover of the text component under the cursor, about */
    public static final Class<ComponentHover> COMPONENTHOVER = ComponentHover.class;
    /** Register namespaced NBT component types before content loads. Call [`ComponentTypesEvent::register`] */
    public static final Class<ComponentTypes> COMPONENTTYPES = ComponentTypes.class;
    /** A player added a compostable item to the composter at `pos`. */
    public static final Class<CompostItem> COMPOSTITEM = CompostItem.class;
    /** Client camera angles before `Camera.setRotation`, third-person mirroring, detached back-off, and sle */
    public static final Class<ComputeCameraAngles> COMPUTECAMERAANGLES = ComputeCameraAngles.class;
    /** Computed world fog RGB, after ordinary effects and before upload. Title panoramas skip it. Only fini */
    public static final Class<ComputeFogColor> COMPUTEFOGCOLOR = ComputeFogColor.class;
    /** World field of view in degrees, after camera easing and fluid/death adjustment, before projection an */
    public static final Class<ComputeFov> COMPUTEFOV = ComputeFov.class;
    /** NeoForge's `ComputeFovModifierEvent`: the effective camera player's FOV scale (the local player, or  */
    public static final Class<ComputeFovModifier> COMPUTEFOVMODIFIER = ComputeFovModifier.class;
    /** Whether a fence, wall, or iron bars or pane of yours connects a side: set `connected` to say whether */
    public static final Class<ConnectsTo> CONNECTSTO = ConnectsTo.class;
    /** Observe an operator-visible log line on a dedicated or integrated server. `level` is `INFO`, `WARN`  */
    public static final Class<ConsoleLine> CONSOLELINE = ConsoleLine.class;
    /** A custom entry of the stack's effective `consumable`, in list order, interleaved with built-in effec */
    public static final Class<ConsumeEffect> CONSUMEEFFECT = ConsumeEffect.class;
    /** The fluid a stack of a mod's own container item holds, as its `neoforge:fluid_container` item model  */
    public static final Class<ContainedFluid> CONTAINEDFLUID = ContainedFluid.class;
    /** Sunrise addition: no NeoForge counterpart. Fired once per container fill, each half of a double ches */
    public static final Class<ContainerLootFilled> CONTAINERLOOTFILLED = ContainerLootFilled.class;
    /** A player opens one of the game's own menus (`ServerPlayer.openMenu`; the job of NeoForge's `PlayerCo */
    public static final Class<ContainerOpened> CONTAINEROPENED = ContainerOpened.class;
    /** A server-only, non-cancellable backing-block notice at `Container.setChanged` / `BlockEntity.setChan */
    public static final Class<ContentsChanged> CONTENTSCHANGED = ContentsChanged.class;
    /** A crafter at `pos` completed recipe `recipe`. */
    public static final Class<CrafterCraft> CRAFTERCRAFT = CrafterCraft.class;
    /** NeoForge's `IItemExtension.getCraftingRemainder(ItemStack)`: what `stack` leaves when consumed by cr */
    public static final Class<CraftingRemainder> CRAFTINGREMAINDER = CraftingRemainder.class;
    /** A fluid source at `pos` (`state`) is about to count towards turning the flowing fluid beside it into */
    public static final Class<CreateFluidSource> CREATEFLUIDSOURCE = CreateFluidSource.class;
    /** Skull models for a mod's own skull types (NeoForge's `EntityRenderersEvent.CreateSkullModels`): call */
    public static final Class<CreateSkullModels> CREATESKULLMODELS = CreateSkullModels.class;
    /** Before a new server level selects its initial world spawn (NeoForge's `LevelEvent.CreateSpawnPositio */
    public static final Class<CreateSpawnPosition> CREATESPAWNPOSITION = CreateSpawnPosition.class;
    /** A creative-mode player sets a slot of their inventory from the creative screen (`ServerGamePacketLis */
    public static final Class<CreativeSlot> CREATIVESLOT = CreativeSlot.class;
    /** `IItemExtension.getCreatorModId`: the mod that made `stack`, which a recipe viewer or tooltip names, */
    public static final Class<CreatorModId> CREATORMODID = CreatorModId.class;
    /** A player ignited a creeper with an item. */
    public static final Class<CreeperIgnite> CREEPERIGNITE = CreeperIgnite.class;
    /** Lightning charged a creeper. */
    public static final Class<CreeperPower> CREEPERPOWER = CreeperPower.class;
    /** NeoForge's `CriticalHitEvent`: a player's melee hit on a living `target_kind` (`minecraft:zombie`, ` */
    public static final Class<CriticalHit> CRITICALHIT = CriticalHit.class;
    /** A crop-like block at `pos` is about to grow on a random tick (NeoForge's `CropGrowEvent.Pre`): crops */
    public static final Class<CropGrowPre> CROPGROWPRE = CropGrowPre.class;
    /** A crop-like block grew (NeoForge's `CropGrowEvent.Post`). Diverges from NeoForge: original_state is  */
    public static final Class<CropGrowPost> CROPGROWPOST = CropGrowPost.class;
    /** NeoForge's `CustomClickActionEvent`: a server player's client sent a `custom` click action (a dialog */
    public static final Class<CustomClickAction> CUSTOMCLICKACTION = CustomClickAction.class;
    /** NeoForge's `ModifyCustomSpawnersEvent`: the server `level` builds its custom spawner list once when  */
    public static final Class<ModifyCustomSpawners> MODIFYCUSTOMSPAWNERS = ModifyCustomSpawners.class;
    /** One boss bar is about to be drawn (NeoForge's `CustomizeGuiOverlayEvent.BossEventProgress`, in `Boss */
    public static final Class<CustomizeBossEventProgress> CUSTOMIZEBOSSEVENTPROGRESS = CustomizeBossEventProgress.class;
    /** The in-game chat is about to be drawn (NeoForge's `CustomizeGuiOverlayEvent.Chat`, in `Gui.renderCha */
    public static final Class<CustomizeChatOverlay> CUSTOMIZECHATOVERLAY = CustomizeChatOverlay.class;
    /** `IItemExtension.damageItem`: the wear `stack` is about to take (`ItemStack.hurtAndBreak`: a tool tha */
    public static final Class<DamageItem> DAMAGEITEM = DamageItem.class;
    /** The data maps of a registry were reloaded on the server or synced to the client (NeoForge's `DataMap */
    public static final Class<DataMapsUpdated> DATAMAPSUPDATED = DataMapsUpdated.class;
    /** The server is assembling its data tables from the world's data packs (`ReloadableServerResources`):  */
    public static final Class<DataPackFiles> DATAPACKFILES = DataPackFiles.class;
    /** Collect recipe types once the joining player exists, after admission and before that player's recipe */
    public static final Class<DatapackSync> DATAPACKSYNC = DatapackSync.class;
    /** Items' default components are bound and readable (NeoForge's `DefaultDataComponentsBoundEvent`); `ca */
    public static final Class<DefaultComponentsBound> DEFAULTCOMPONENTSBOUND = DefaultComponentsBound.class;
    /** `BlockBehaviour.getDestroyProgress(state, player, level, pos)`: the share of `state` that one tick o */
    public static final Class<DestroyProgress> DESTROYPROGRESS = DestroyProgress.class;
    /** The server's difficulty changed, from `from` to `to` (`peaceful`, `easy`, `normal`, `hard`; NeoForge */
    public static final Class<DifficultyChanged> DIFFICULTYCHANGED = DifficultyChanged.class;
    /** `DispenserBlock.getDispenseMethod`: choose a behaviour for any item, including vanilla items, on the */
    public static final Class<DispenseItem> DISPENSEITEM = DispenseItem.class;
    /** `DispenserBlock.getDispenseMethod`, before the item's `dispense_item`: the block the dispenser faces */
    public static final Class<DispenseMethod> DISPENSEMETHOD = DispenseMethod.class;
    /** The End's dragon fight is about to tick (`EnderDragonFight.tick`, which `ServerLevel.tick` runs befo */
    public static final Class<DragonFightTick> DRAGONFIGHTTICK = DragonFightTick.class;
    /** The End's dragon fight was won: its own dragon died, by its death animation or `/kill` (`EnderDragon */
    public static final Class<DragonFightWon> DRAGONFIGHTWON = DragonFightWon.class;
    /** The End's dragon respawn reached `stage` (`EnderDragonFight.setRespawnStage`, and `respawnDragon`'s  */
    public static final Class<DragonRespawnStage> DRAGONRESPAWNSTAGE = DragonRespawnStage.class;
    /**  */
    public static final Class<DrawContext> DRAWCONTEXT = DrawContext.class;
    /**  */
    public static final Class<BlockEntityDrawContext> BLOCKENTITYDRAWCONTEXT = BlockEntityDrawContext.class;
    /** NeoForge's `EffectParticleModificationEvent`, vanilla's `LivingEntity.updateSynchronizedMobEffectPar */
    public static final Class<EffectParticleModification> EFFECTPARTICLEMODIFICATION = EffectParticleModification.class;
    /** Register emissive overlay sprite pairs (`EmissiveSpriteRegistration`) at client startup and on every */
    public static final Class<Emissive> EMISSIVE = Emissive.class;
    /** `IDispensibleContainerItemExtension.emptyContents`: `stack` (a bucket of a mod fluid, a jar, a canis */
    public static final Class<EmptyContents> EMPTYCONTENTS = EmptyContents.class;
    /** A server player applied an enchantment at `pos`; `item` is the finished item and `levels` the levels */
    public static final Class<EnchantItem> ENCHANTITEM = EnchantItem.class;
    /** The enchanting power the supplied `state` at `pos` gives the table at `table_pos` (`IBlockExtension. */
    public static final Class<EnchantPowerBonus> ENCHANTPOWERBONUS = EnchantPowerBonus.class;
    /** NeoForge's `EnchantedBlockLootEvent`: a block's loot table is reading the level of `enchantment` on  */
    public static final Class<EnchantedBlockLoot> ENCHANTEDBLOCKLOOT = EnchantedBlockLoot.class;
    /** An entity's loot table reads an enchantment's level (NeoForge's `EnchantedEntityLootEvent`): asked i */
    public static final Class<EnchantedEntityLoot> ENCHANTEDENTITYLOOT = EnchantedEntityLoot.class;
    /** An enchanting table at `pos` drew the level of one offer (`EnchantmentMenu.slotsChanged`, after `get */
    public static final Class<EnchantmentLevelSet> ENCHANTMENTLEVELSET = EnchantmentLevelSet.class;
    /** An End crystal of the End's dragon fight was destroyed, by damage or `/kill` (`EnderDragonFight.onCr */
    public static final Class<EndCrystalDestroyed> ENDCRYSTALDESTROYED = EndCrystalDestroyed.class;
    /** An enderman or a shulker is about to teleport on its own (`EntityTeleportEvent.EnderEntity`). A mod  */
    public static final Class<EnderEntityTeleport> ENDERENTITYTELEPORT = EnderEntityTeleport.class;
    /** `player` stares at `enderman` (NeoForge's `EndermanAngerEvent`, at the end of `Enderman.isBeingStare */
    public static final Class<EndermanAnger> ENDERMANANGER = EndermanAnger.class;
    /** A server player's or mob's ender pearl is about to teleport its `owner` (`EntityTeleportEvent.EnderP */
    public static final Class<EnderPearlTeleport> ENDERPEARLTELEPORT = EnderPearlTeleport.class;
    /** Entities from `chunk` finished loading into the server world. `count` is the number of saved entity  */
    public static final Class<EntitiesLoad> ENTITIESLOAD = EntitiesLoad.class;
    /** Entities in `chunk` left the active server world and were queued for saving. `count` is the number o */
    public static final Class<EntitiesUnload> ENTITIESUNLOAD = EntitiesUnload.class;
    /** A mob broke the door at `pos`. */
    public static final Class<EntityBreakDoor> ENTITYBREAKDOOR = EntityBreakDoor.class;
    /** Two mobs completed a breeding action. `child` is absent when vanilla lays an egg instead of creating */
    public static final Class<EntityBreed> ENTITYBREED = EntityBreed.class;
    /** A mob changed a block at `pos`, after the new state was applied. */
    public static final Class<EntityChangeBlock> ENTITYCHANGEBLOCK = EntityChangeBlock.class;
    /** An entity changes the block at `pos` from `from` to `to`, before its neighbour updates. `player` is  */
    public static final Class<EntityChangeBlockPre> ENTITYCHANGEBLOCKPRE = EntityChangeBlockPre.class;
    /** A new entity is being made (NeoForge's `EntityEvent.EntityConstructing`, vanilla's `Entity.<init>`): */
    public static final Class<EntityConstructing> ENTITYCONSTRUCTING = EntityConstructing.class;
    /** A mob is about to drop `count` of `item` at `pos` (Bukkit's `EntityDropItemEvent`). */
    public static final Class<EntityDropItem> ENTITYDROPITEM = EntityDropItem.class;
    /** A bee entered the hive at `pos` and was stored there. */
    public static final Class<EntityEnterBlock> ENTITYENTERBLOCK = EntityEnterBlock.class;
    /** A mob entered love mode after player interaction. `player` is the feeder when known. */
    public static final Class<EntityEnterLoveMode> ENTITYENTERLOVEMODE = EntityEnterLoveMode.class;
    /** `entity` moved from the 16x16x16 section `old_section` into `new_section` (NeoForge's `EntityEvent.E */
    public static final Class<EntityEnteringSection> ENTITYENTERINGSECTION = EntityEnteringSection.class;
    /** An entity's block sweep crossed a block state this part is attached to (`Block.entityInside`), and t */
    public static final Class<EntityInside> ENTITYINSIDE = EntityInside.class;
    /** A player right-clicks the entity `entity` (`Entity.getId`) of type `kind` (`minecraft:cow`) with `ha */
    public static final Class<EntityInteract> ENTITYINTERACT = EntityInteract.class;
    /** a right-click on an entity with the point clicked: `entity_interact_specific` hears the entity, its  */
    public static final Class<EntityInteractSpecific> ENTITYINTERACTSPECIFIC = EntityInteractSpecific.class;
    /** Decide whether an entity is invulnerable to this specific damage source (`Entity.isInvulnerableTo`). */
    public static final Class<EntityInvulnerabilityCheck> ENTITYINVULNERABILITYCHECK = EntityInvulnerabilityCheck.class;
    /** Before a player's tick on both logical sides (NeoForge 26.3 `PlayerTickEvent.Pre`). Non-cancellable. */
    public static final Class<PlayerTickPre> PLAYERTICKPRE = PlayerTickPre.class;
    /** After a player's tick on both logical sides (NeoForge 26.3 `PlayerTickEvent.Post`). Non-cancellable. */
    public static final Class<PlayerTickPost> PLAYERTICKPOST = PlayerTickPost.class;
    /** An entity joins the server level `dimension` (NeoForge's `EntityJoinLevelEvent`): vanilla's `Persist */
    public static final Class<EntityJoinLevel> ENTITYJOINLEVEL = EntityJoinLevel.class;
    /** An entity leaves a level `dimension` on either logical side (NeoForge's `EntityLeaveLevelEvent`, van */
    public static final Class<EntityLeaveLevel> ENTITYLEAVELEVEL = EntityLeaveLevel.class;
    /** May `entity` change the world? (NeoForge's `EntityMobGriefingEvent`, `EventHooks.canEntityGrief`.) ` */
    public static final Class<EntityMobGriefing> ENTITYMOBGRIEFING = EntityMobGriefing.class;
    /** Movement phase 3 (Move, `Entity.move`): one physical `Entity.move` invocation (#2414, design #2308,  */
    public static final Class<EntityMove> ENTITYMOVE = EntityMove.class;
    /** Whether an entity the client draws has the glowing outline, and in which colour (`Entity.isCurrently */
    public static final Class<EntityOutline> ENTITYOUTLINE = EntityOutline.class;
    /** `BlockEvent.EntityPlaceEvent` (and `EntityMultiPlaceEvent`, which extends it): `placer` places `stat */
    public static final Class<EntityPlace> ENTITYPLACE = EntityPlace.class;
    /** A server entity finished its portal wait and is beginning to leave `dimension` through `pos`. The de */
    public static final Class<EntityPortal> ENTITYPORTAL = EntityPortal.class;
    /** A guest player's synchronized pose changed from `from` to `to`. */
    public static final Class<EntityPoseChange> ENTITYPOSECHANGE = EntityPoseChange.class;
    /** An entity's dimensions are being resolved for `pose` (NeoForge's `EntityEvent.Size`, fired from vani */
    public static final Class<EntitySize> ENTITYSIZE = EntitySize.class;
    /** A lightning bolt is about to hit `entity` (NeoForge's `EntityStruckByLightningEvent`, before `Entity */
    public static final Class<EntityStruckByLightning> ENTITYSTRUCKBYLIGHTNING = EntityStruckByLightning.class;
    /** A mob became tamed after its owner and persistent state were set. */
    public static final Class<EntityTame> ENTITYTAME = EntityTame.class;
    /** A server entity was moved by a same-level teleport command, after its position changed. `entity` is  */
    public static final Class<EntityTeleport> ENTITYTELEPORT = EntityTeleport.class;
    /** The entity `entity` of type `kind` ticked in the level `dimension` (NeoForge's `EntityTickEvent.Post */
    public static final Class<EntityTickPost> ENTITYTICKPOST = EntityTickPost.class;
    /** The entity `entity` of type `kind` (`minecraft:zombie`, `minecraft:item`) is about to tick in the le */
    public static final Class<EntityTickPre> ENTITYTICKPRE = EntityTickPre.class;
    /** A guest's fall flying state changed on the server. The change has already been applied. */
    public static final Class<EntityToggleGlide> ENTITYTOGGLEGLIDE = EntityToggleGlide.class;
    /** `entity` is about to travel to the level `dimension` (NeoForge's `EntityTravelToDimensionEvent`), be */
    public static final Class<EntityTravelToDimension> ENTITYTRAVELTODIMENSION = EntityTravelToDimension.class;
    /** A leashed mob's leash was removed, before any lead drop is handled (Bukkit's `EntityUnleashEvent`). */
    public static final Class<EntityUnleash> ENTITYUNLEASH = EntityUnleash.class;
    /** An experience bottle broke and its experience was awarded. */
    public static final Class<ExpBottle> EXPBOTTLE = ExpBottle.class;
    /** Experience before enchantments (`IBlockExtension.getExpDrop`). First answer replaces vanilla samplin */
    public static final Class<ExpDrop> EXPDROP = ExpDrop.class;
    /** Whether the experience orb `into` takes the orb `from` in (vanilla's `ExperienceOrb.canMerge`): the  */
    public static final Class<ExperienceOrbCanMerge> EXPERIENCEORBCANMERGE = ExperienceOrbCanMerge.class;
    /** The experience orb `into` (`into_value` points, `into_count` orbs) is about to take `from` (`from_va */
    public static final Class<ExperienceOrbMerge> EXPERIENCEORBMERGE = ExperienceOrbMerge.class;
    /** An explosion at `center` in `dimension` (`minecraft:overworld`) is about to break `blocks` and reach */
    public static final Class<ExplosionDetonate> EXPLOSIONDETONATE = ExplosionDetonate.class;
    /** An explosion at `center` in `dimension`, about to break `blocks`, pushes `entity` (None for a player */
    public static final Class<ExplosionKnockback> EXPLOSIONKNOCKBACK = ExplosionKnockback.class;
    /** A server explosion is about to begin at `center`, with `radius` (Bukkit's `ExplosionPrimeEvent`). Th */
    public static final Class<ExplosionPrime> EXPLOSIONPRIME = ExplosionPrime.class;
    /** On an authoritative server, the explosion resistance of the block `state` at `pos` against `explosio */
    public static final Class<ExplosionResistance> EXPLOSIONRESISTANCE = ExplosionResistance.class;
    /** A server explosion is about to happen (`ExplosionEvent.Start`, in `ServerLevel.explode` before `Serv */
    public static final Class<ExplosionStart> EXPLOSIONSTART = ExplosionStart.class;
    /** Add block states to an existing POI type (NeoForge `ExtendPoiTypesEvent`): a mod's bed to `minecraft */
    public static final Class<ExtendPoiTypes> EXTENDPOITYPES = ExtendPoiTypes.class;
    /** Before an overlay from `ScreenEffectRenderer` is drawn, once a frame per eligible overlay: `Block` w */
    public static final Class<ExtractBlockScreenEffect> EXTRACTBLOCKSCREENEFFECT = ExtractBlockScreenEffect.class;
    /** A falling block of `state` ticked and is still in the air (`IFallableExtension.fallingTick`): `entit */
    public static final Class<FallingTick> FALLINGTICK = FallingTick.class;
    /** A player or mob that fell onto farmland is about to turn it to its base block (`BlockEvent.FarmlandT */
    public static final Class<FarmlandTrample> FARMLANDTRAMPLE = FarmlandTrample.class;
    /** Whether `state`, the neighbour of a fence gate, counts as a wall for that gate's `in_wall` property  */
    public static final Class<FenceGateInWall> FENCEGATEINWALL = FenceGateInWall.class;
    /** A player fills an empty bucket (`stack`) at `pos`: `BucketItem.use`'s pickup branch, once `Level.may */
    public static final Class<FillBucket> FILLBUCKET = FillBucket.class;
    /** NeoForge's `FinalizeSpawnEvent`: the unspawned mob of type `kind` is at `pos`. Where vanilla calls ` */
    public static final Class<FinalizeSpawn> FINALIZESPAWN = FinalizeSpawn.class;
    /** How fire treats the block `state` at `pos` on either side (`FireBlock.setFlammable(block, igniteOdds */
    public static final Class<FireOdds> FIREODDS = FireOdds.class;
    /** A firework rocket completed its explosion effects. */
    public static final Class<FireworkExplode> FIREWORKEXPLODE = FireworkExplode.class;
    /** A fishing bobber `bobber` at `position` in `level` is flying or floating outside water (`FishingHook */
    public static final Class<FishingMedium> FISHINGMEDIUM = FishingMedium.class;
    /** Once for each frame presented, in a world or not, after that frame's `render_frame_post` (NeoForge's */
    public static final Class<FlipFrame> FLIPFRAME = FlipFrame.class;
    /** The current of the fluid block at `pos` (`FlowingFluid.getFlow`, the vector that pushes an entity st */
    public static final Class<FluidFlow> FLUIDFLOW = FluidFlow.class;
    /** A flowing fluid at `pos` is about to change level. `fluid` is `water` or `lava`; the levels are 0 th */
    public static final Class<FluidLevelChange> FLUIDLEVELCHANGE = FluidLevelChange.class;
    /** May `fluid` flow from the cell `from` (`from_state`) one step toward `direction`, into the cell `to` */
    public static final Class<FluidPassage> FLUIDPASSAGE = FluidPassage.class;
    /** Liquid at `liquid_pos` is about to place `state` at `pos`. Set `cancel` to prevent placement or chan */
    public static final Class<FluidPlaceBlock> FLUIDPLACEBLOCK = FluidPlaceBlock.class;
    /** How a mod's world fluid flows at `pos`, starting from what it declared (NeoForge's `BaseFlowingFluid */
    public static final Class<FluidRules> FLUIDRULES = FluidRules.class;
    /** The fluid at `pos` is about to run its scheduled tick (`FlowingFluid.tick`). `fluid` is `water`, `la */
    public static final Class<FluidTick> FLUIDTICK = FluidTick.class;
    /** `FluidTooltipEvent`: the tooltip of `stack`, a fluid the game draws a slot of (the recipe viewer's f */
    public static final Class<FluidTooltip> FLUIDTOOLTIP = FluidTooltip.class;
    /** The food level of the server player `player` (`name`) is about to change from `from` to `to` (Bukkit */
    public static final Class<FoodLevelChanged> FOODLEVELCHANGED = FoodLevelChanged.class;
    /**  */
    public static final Class<FrameGraphContext> FRAMEGRAPHCONTEXT = FrameGraphContext.class;
    /** Set up data-driven mod offscreen render passes at the start of level rendering, before world passes  */
    public static final Class<FrameGraphSetup> FRAMEGRAPHSETUP = FrameGraphSetup.class;
    /** The frame rate this window is about to be held to: Max Framerate after the inactivity throttle and B */
    public static final Class<FramerateLimit> FRAMERATELIMIT = FramerateLimit.class;
    /** The friction of `state` at `pos` (`IBlockExtension.getFriction`), for an optional entity handle. The */
    public static final Class<Friction> FRICTION = Friction.class;
    /** A furnace at `pos` consumed fuel and began or resumed burning it. `fuel` is the item consumed from i */
    public static final Class<FurnaceBurn> FURNACEBURN = FurnaceBurn.class;
    /** A furnace finished smelting `item` into `result` at `pos`. Server-side. */
    public static final Class<FurnaceSmelt> FURNACESMELT = FurnaceSmelt.class;
    /** A furnace at `pos` began cooking `item` (its cooking timer advanced from zero). Server-side. */
    public static final Class<FurnaceStartSmelt> FURNACESTARTSMELT = FurnaceStartSmelt.class;
    /** A server game rule `rule` (`minecraft:keep_inventory`) was set to `value` (`GameRuleChangedEvent`, f */
    public static final Class<GameRuleChanged> GAMERULECHANGED = GameRuleChanged.class;
    /** The game process is shutting down, after the client or dedicated server has stopped. Fires once on t */
    public static final Class<GameShuttingDown> GAMESHUTTINGDOWN = GameShuttingDown.class;
    /** `GatherEffectScreenTooltipsEvent`: the tooltip of the effect panel the cursor is over beside the sur */
    public static final Class<GatherEffectScreenTooltips> GATHEREFFECTSCREENTOOLTIPS = GatherEffectScreenTooltips.class;
    /** `GatherSkippedAttributeTooltipsEvent`: the attribute modifiers a stack's tooltip leaves out (`ItemSt */
    public static final Class<GatherSkippedAttributeTooltips> GATHERSKIPPEDATTRIBUTETOOLTIPS = GatherSkippedAttributeTooltips.class;
    /** Whether what `player` wears on their head disguises their gaze from `observer` (NeoForge's `IItemExt */
    public static final Class<GazeDisguise> GAZEDISGUISE = GazeDisguise.class;
    /** What damage does to a general entity row of type `kind` (`mymod:potato`): vanilla's `Entity.hurtServ */
    public static final Class<GeneralEntityHurt> GENERALENTITYHURT = GeneralEntityHurt.class;
    /** The authoritative tick of one general entity row of type `kind` (`mymod:robot`) in the server level' */
    public static final Class<GeneralEntityTick> GENERALENTITYTICK = GeneralEntityTick.class;
    /** NeoForge's `IClientItemExtensions.getArmPose`: the pose of the arm that holds `stack` in `hand`, as  */
    public static final Class<GetArmPose> GETARMPOSE = GetArmPose.class;
    /** `GetEnchantmentLevelEvent`: the enchantments gameplay sees on `stack`, starting from its own `minecr */
    public static final Class<GetEnchantmentLevel> GETENCHANTMENTLEVEL = GetEnchantmentLevel.class;
    /** A grindstone at `pos` made its result after its inputs changed, for the server player `player` (UUID */
    public static final Class<GrindstonePlace> GRINDSTONEPLACE = GrindstonePlace.class;
    /** The server player `player` (UUID) and `player_entity_id` took a grindstone's result at `pos` (`Grind */
    public static final Class<GrindstoneTake> GRINDSTONETAKE = GrindstoneTake.class;
    /** After the complete body of a vanilla or mod HUD layer (`RenderGuiLayerEvent.Post`). Fires once with  */
    public static final Class<GuiLayerPost> GUILAYERPOST = GuiLayerPost.class;
    /** Before a vanilla or mod HUD layer (`RenderGuiLayerEvent.Pre`). Draw below the layer through `event.d */
    public static final Class<GuiLayerPre> GUILAYERPRE = GuiLayerPre.class;
    /** The first-person hand is drawn (see [`HandDrawn`]), on every frame [`world_drawn`] runs, with no han */
    public static final Class<HandDrawn> HANDDRAWN = HandDrawn.class;
    /** An item frame (`minecraft:item_frame`, `minecraft:glow_item_frame`) or a painting (`minecraft:painti */
    public static final Class<HangingBreak> HANGINGBREAK = HangingBreak.class;
    /** A server player places a hanging entity: an item frame (`minecraft:item_frame`, `minecraft:glow_item */
    public static final Class<HangingPlace> HANGINGPLACE = HangingPlace.class;
    /** `BlockState.hasAnalogOutputSignal`: set `output` for a block of yours that comparators read (how ful */
    public static final Class<HasAnalogOutput> HASANALOGOUTPUT = HasAnalogOutput.class;
    /** Tint one third-person held-item submission in the world, for a player, mob or armor stand. `entity_i */
    public static final Class<HeldItemTint> HELDITEMTINT = HeldItemTint.class;
    /** NeoForge's `IItemExtension.getHighlightTip`: the name drawn above the hotbar when `stack` is selecte */
    public static final Class<HighlightTip> HIGHLIGHTTIP = HighlightTip.class;
    /** A hopper selected a container while searching for items to push or pull. Exactly one of `container`  */
    public static final Class<HopperInventorySearch> HOPPERINVENTORYSEARCH = HopperInventorySearch.class;
    /** A hopper at `pos` is about to pick up `count` of `item`. Set `cancel` to leave the dropped stack in  */
    public static final Class<HopperPickupItem> HOPPERPICKUPITEM = HopperPickupItem.class;
    /**  */
    public static final Class<PlayerSendMap> PLAYERSENDMAP = PlayerSendMap.class;
    /** Edit the stock hotbar's attack indicator for this draw only (`Hud.extractItemHotbar`). After item ex */
    public static final Class<HotbarAttackIndicatorProgress> HOTBARATTACKINDICATORPROGRESS = HotbarAttackIndicatorProgress.class;
    /** Once per actual `HumanoidModel.setupAnim` invocation, after head/walk/riding setup and before arm pr */
    public static final Class<HumanoidSetupAnim> HUMANOIDSETUPANIM = HumanoidSetupAnim.class;
    /** A player's hit landed on the mob `entity` of type `kind` (`minecraft:zombie`), holding `stack`: wher */
    public static final Class<HurtEnemy> HURTENEMY = HurtEnemy.class;
    /** On an authoritative server, whether lava sets fire beside the block `state` at `pos` (`LavaFluid.isF */
    public static final Class<IgnitedByLava> IGNITEDBYLAVA = IgnitedByLava.class;
    /** Define one occurrence of a custom ingredient named by a non-`minecraft:` recipe entry. Return `None` */
    public static final Class<Ingredient> INGREDIENT = Ingredient.class;
    /** A key event after handling, the window's or the control socket's `key` (one press, then one release  */
    public static final Class<InputKey> INPUTKEY = InputKey.class;
    /** A projectile hit something (NeoForge's `ProjectileImpactEvent`, posted where vanilla's projectile ha */
    public static final Class<ProjectileImpact> PROJECTILEIMPACT = ProjectileImpact.class;
    /** An entity mounts or dismounts a vehicle (NeoForge's `EntityMountEvent`, posted from `Entity.startRid */
    public static final Class<EntityMount> ENTITYMOUNT = EntityMount.class;
    /** An interaction mapping is about to act on the tick's crosshair target. `attempt` distinguishes a que */
    public static final Class<InteractionKeyMappingTriggered> INTERACTIONKEYMAPPINGTRIGGERED = InteractionKeyMappingTriggered.class;
    /** A server player is about to open an inventory supplied by a block at `pos`. Set `cancel` to leave th */
    public static final Class<InventoryBlockStart> INVENTORYBLOCKSTART = InventoryBlockStart.class;
    /** A hopper is about to move one item between containers, a composter's bone meal included. Set `cancel */
    public static final Class<InventoryMoveItem> INVENTORYMOVEITEM = InventoryMoveItem.class;
    /** A server tick of the stack a player carries in `slot`, where `Inventory.tick` calls `Item.inventoryT */
    public static final Class<InventoryTick> INVENTORYTICK = InventoryTick.class;
    /** `BonemealableBlock.isBonemealSuccess` for a block that answered `is_valid_bonemeal_target`, after it */
    public static final Class<IsBonemealSuccess> ISBONEMEALSUCCESS = IsBonemealSuccess.class;
    /** NeoForge's `IItemExtension.isCombineRepairable`: may two of `stack`'s item be combined in a crafting */
    public static final Class<IsCombineRepairable> ISCOMBINEREPAIRABLE = IsCombineRepairable.class;
    /** Whether the soil this part is attached to, the block `state` at `pos` under a growing crop, counts a */
    public static final Class<IsFertile> ISFERTILE = IsFertile.class;
    /** On an authoritative server, whether the block `state` at `pos`, under a fire, keeps that fire burnin */
    public static final Class<IsFireSource> ISFIRESOURCE = IsFireSource.class;
    /** Whether a living entity climbs the block state this part is attached to (`IBlockExtension.isLadder`, */
    public static final Class<IsLadder> ISLADDER = IsLadder.class;
    /** NeoForge's `IItemExtension.isNotReplaceableByPickAction`: must a pick (the pick-block key) leave `st */
    public static final Class<IsNotReplaceableByPickAction> ISNOTREPLACEABLEBYPICKACTION = IsNotReplaceableByPickAction.class;
    /** Changes whether a path of a `PathComputationType` (`Land`, `Water` or `Air`) may go through a block  */
    public static final Class<IsPathfindable> ISPATHFINDABLE = IsPathfindable.class;
    /** NeoForge's `IItemExtension.isPiglinCurrency`: is `stack` barter currency to a piglin (`PiglinAi.isBa */
    public static final Class<IsPiglinCurrency> ISPIGLINCURRENCY = IsPiglinCurrency.class;
    /** Whether a player can respawn inside `state` at a forced spawn point (`Block.isPossibleToRespawnInThi */
    public static final Class<IsPossibleToRespawnIn> ISPOSSIBLETORESPAWNIN = IsPossibleToRespawnIn.class;
    /** NeoForge's `IItemExtension.isPrimaryItemFor`: is `stack`'s item primary for `enchantment` (an id suc */
    public static final Class<IsPrimaryItemFor> ISPRIMARYITEMFOR = IsPrimaryItemFor.class;
    /** Whether the block state this part is attached to stops a sneaking player's slide down a climbable as */
    public static final Class<IsScaffolding> ISSCAFFOLDING = IsScaffolding.class;
    /** Whether `entity` can be sheared now with `shears` (NeoForge's `IShearable.isShearable`), asked where */
    public static final Class<IsShearable> ISSHEARABLE = IsShearable.class;
    /** `BlockState.isSignalSource`: set `source` for a block of yours that gives a signal, so redstone wire */
    public static final Class<IsSignalSource> ISSIGNALSOURCE = IsSignalSource.class;
    /** A block nothing in Sunrise knows a `BonemealableBlock` for is about to take bone meal: vanilla's `Bo */
    public static final Class<IsValidBonemealTarget> ISVALIDBONEMEALTARGET = IsValidBonemealTarget.class;
    /** Whether the position `offset` from the enchanting table at `table_pos` counts as a bookshelf (`Encha */
    public static final Class<IsValidBookShelf> ISVALIDBOOKSHELF = IsValidBookShelf.class;
    /** `native_item_after_vertical_collision` lends a dropped item's active stack after vertical collision  */
    public static final Class<ItemAfterVerticalCollision> ITEMAFTERVERTICALCOLLISION = ItemAfterVerticalCollision.class;
    /** `IItemExtension.onLeftClickEntity`: `player` (the acting player's UUID), holding `stack` in the main */
    public static final Class<OnLeftClickEntity> ONLEFTCLICKENTITY = OnLeftClickEntity.class;
    /** `IItemExtension.onEntitySwing`: the player in place (`entity`, its `Entity.getId` when known) is abo */
    public static final Class<OnEntitySwing> ONENTITYSWING = OnEntitySwing.class;
    /** `ItemAttributeModifierEvent`: the attribute modifiers `stack` grants (`ItemStack.getAttributeModifie */
    public static final Class<ItemAttributeModifier> ITEMATTRIBUTEMODIFIER = ItemAttributeModifier.class;
    /** The small bar `GuiGraphicsExtractor.itemDecorations` draws under an item, wherever the game shows on */
    public static final Class<ItemBar> ITEMBAR = ItemBar.class;
    /**  */
    public static final Class<ItemComponentsNote0> ITEMCOMPONENTSNOTE0 = ItemComponentsNote0.class;
    /**  */
    public static final Class<ItemComponentsNote1> ITEMCOMPONENTSNOTE1 = ItemComponentsNote1.class;
    /**  */
    public static final Class<ItemComponentsNote2> ITEMCOMPONENTSNOTE2 = ItemComponentsNote2.class;
    /**  */
    public static final Class<ItemComponentsNote3> ITEMCOMPONENTSNOTE3 = ItemComponentsNote3.class;
    /**  */
    public static final Class<ItemComponentsNote4> ITEMCOMPONENTSNOTE4 = ItemComponentsNote4.class;
    /** On an authoritative server, a cauldron at `pos` is about to change fill level from `from_level` to ` */
    public static final Class<CauldronLevelChanged> CAULDRONLEVELCHANGED = CauldronLevelChanged.class;
    /** A server player or fox that ate chorus fruit (or another item with the `teleport_randomly` consume e */
    public static final Class<ItemConsumptionTeleport> ITEMCONSUMPTIONTELEPORT = ItemConsumptionTeleport.class;
    /** A player took a crafting grid's result (`ResultSlot.onTake`, NeoForge's `PlayerEvent.ItemCraftedEven */
    public static final Class<ItemCrafted> ITEMCRAFTED = ItemCrafted.class;
    /** Append an item's custom decorations after its default bar, cooldown and count. `draw` lends a [`GuiC */
    public static final Class<ItemDecorations> ITEMDECORATIONS = ItemDecorations.class;
    /** `IItemExtension.onDestroyed` (vanilla `ItemStack.onDestroyed`): a dropped item entity holding `stack */
    public static final Class<ItemDestroyed> ITEMDESTROYED = ItemDestroyed.class;
    /** A dropped item reaches its lifespan on the server (`ItemEntity.tick`, NeoForge's `EventHooks.onItemE */
    public static final Class<ItemExpire> ITEMEXPIRE = ItemExpire.class;
    /** A server player `player` (UUID) and `player_entity_id` reels in a catch: `ItemFishedEvent` in `Fishi */
    public static final Class<ItemFished> ITEMFISHED = ItemFished.class;
    /** `ItemStack.interactLivingEntity`: after ordinary entity interactions pass, for an alive native Mob a */
    public static final Class<ItemInteractMob> ITEMINTERACTMOB = ItemInteractMob.class;
    /** Client-side evaluation of a mod's namespaced conditional item model property. Set value only for a p */
    public static final Class<ItemModelProperty> ITEMMODELPROPERTY = ItemModelProperty.class;
    /** Vanilla's `Item.getName(ItemStack)`: the name of `stack` from its components, so one mod item has ma */
    public static final Class<ItemName> ITEMNAME = ItemName.class;
    /** `player` touches the ground item entity `item` (`ItemEntity.playerTouch`), before its pickup delay a */
    public static final Class<ItemPickedUp> ITEMPICKEDUP = ItemPickedUp.class;
    /** `player` picked up all or part of the stack of the ground item entity `item` (`ItemEntity.playerTouc */
    public static final Class<ItemPickedUpPost> ITEMPICKEDUPPOST = ItemPickedUpPost.class;
    /** `FurnaceResultSlot.checkTakeAchievements` ran at a furnace, blast furnace or smoker's result slot wi */
    public static final Class<ItemSmelted> ITEMSMELTED = ItemSmelted.class;
    /** A dropped item entity was successfully added to the server level. */
    public static final Class<ItemSpawn> ITEMSPAWN = ItemSpawn.class;
    /** NeoForge's `ItemStackedOnOtherEvent` and vanilla's `Item.overrideStackedOnOther` / `Item.overrideOth */
    public static final Class<ItemStackedOnOther> ITEMSTACKEDONOTHER = ItemStackedOnOther.class;
    /** `ItemTooltipEvent`: the whole tooltip of `stack` (`ItemStack.getTooltipLines`), once its name, the i */
    public static final Class<ItemTooltip> ITEMTOOLTIP = ItemTooltip.class;
    /** `ItemTossEvent`: `player` tosses the item entity `item` (`Player.drop`: the drop key, a menu's throw */
    public static final Class<ItemToss> ITEMTOSS = ItemToss.class;
    /** Declare items in code once at startup on each side, before resources load. Pass each `mod_api::Item` */
    public static final Class<Items> ITEMS = Items.class;
    /** A physical key or mouse button bound to the gameplay mapping `mapping` (`key.jump`, `key.attack`...) */
    public static final Class<KeyMappingPre> KEYMAPPINGPRE = KeyMappingPre.class;
    /** A non-persistent leaf block at distance 7 is about to decay at `pos`. Set `cancel` to keep it. Serve */
    public static final Class<LeavesDecay> LEAVESDECAY = LeavesDecay.class;
    /** A player left-clicks the block `state` at `pos`, `face` the face hit (`[0, 1, 0]` is the top): where */
    public static final Class<LeftClickBlock> LEFTCLICKBLOCK = LeftClickBlock.class;
    /** The local player left-clicks empty space, with any main-hand stack. Client-side only; the server doe */
    public static final Class<LeftClickEmpty> LEFTCLICKEMPTY = LeftClickEmpty.class;
    /**  */
    public static final Class<LevelBlockWritesNote0> LEVELBLOCKWRITESNOTE0 = LevelBlockWritesNote0.class;
    /**  */
    public static final Class<LevelBlockWritesNote1> LEVELBLOCKWRITESNOTE1 = LevelBlockWritesNote1.class;
    /** `dimension`'s level opened on the server (NeoForge's `LevelEvent.Load`, posted in `MinecraftServer.c */
    public static final Class<LevelLoad> LEVELLOAD = LevelLoad.class;
    /**  */
    public static final Class<LevelReadsNote0> LEVELREADSNOTE0 = LevelReadsNote0.class;
    /**  */
    public static final Class<LevelReadsNote1> LEVELREADSNOTE1 = LevelReadsNote1.class;
    /**  */
    public static final Class<LevelReadsNote3> LEVELREADSNOTE3 = LevelReadsNote3.class;
    /**  */
    public static final Class<LevelReadsNote2> LEVELREADSNOTE2 = LevelReadsNote2.class;
    /**  */
    public static final Class<LevelReadsNote4> LEVELREADSNOTE4 = LevelReadsNote4.class;
    /**  */
    public static final Class<LevelReadsNote5> LEVELREADSNOTE5 = LevelReadsNote5.class;
    /** `dimension`'s level was saved (NeoForge's `LevelEvent.Save`, in `ServerLevel.save`): its level data, */
    public static final Class<LevelSave> LEVELSAVE = LevelSave.class;
    /** A sound is about to play at `position` in `level` (NeoForge's `PlayLevelSoundEvent.AtPosition`, in ` */
    public static final Class<PlayLevelSoundAtPosition> PLAYLEVELSOUNDATPOSITION = PlayLevelSoundAtPosition.class;
    /** A sound bound to `entity` is about to play (NeoForge's `PlayLevelSoundEvent.AtEntity`, in `Level.pla */
    public static final Class<PlayLevelSoundAtEntity> PLAYLEVELSOUNDATENTITY = PlayLevelSoundAtEntity.class;
    /** After a successful level tick pass on either logical side; never after a failed tick. The server tic */
    public static final Class<LevelTickPost> LEVELTICKPOST = LevelTickPost.class;
    /** Before a level's tick pass on either logical side. `level` identifies the level. The server ticks el */
    public static final Class<LevelTickPre> LEVELTICKPRE = LevelTickPre.class;
    /** `dimension`'s level closed (NeoForge's `LevelEvent.Unload`, posted after `level.close()` in `Minecra */
    public static final Class<LevelUnload> LEVELUNLOAD = LevelUnload.class;
    /** The light the block `state` emits at `pos` in `dimension` (`IBlockExtension.getLightEmission`), for  */
    public static final Class<LightEmission> LIGHTEMISSION = LightEmission.class;
    /** A server lightning bolt is about to be created. `cause` is `weather`, `trident`, `command` or `mod`  */
    public static final Class<LightningStrike> LIGHTNINGSTRIKE = LightningStrike.class;
    /** An entity's breathing this tick (`LivingBreatheEvent`, posted from `LivingEntity.baseTick` every tic */
    public static final Class<LivingBreathe> LIVINGBREATHE = LivingBreathe.class;
    /** A mob is about to change its target. `original_target` is the target requested by the game, or none  */
    public static final Class<LivingChangeTarget> LIVINGCHANGETARGET = LivingChangeTarget.class;
    /** A mob converted into another type (NeoForge's `LivingConversionEvent.Post`): `converted` replaces `e */
    public static final Class<LivingConversionPost> LIVINGCONVERSIONPOST = LivingConversionPost.class;
    /** A mob is about to convert into another type (NeoForge's `LivingConversionEvent.Pre`, vanilla's `Mob. */
    public static final Class<LivingConversionPre> LIVINGCONVERSIONPRE = LivingConversionPre.class;
    /** NeoForge's `LivingDamageEvent.Post`: entity `entity` of type `kind` has been hurt by the hit `contai */
    public static final Class<LivingDamagePost> LIVINGDAMAGEPOST = LivingDamagePost.class;
    /** NeoForge's `LivingDamageEvent.Pre`: `LivingEntity.actuallyHurt` of entity `entity` of type `kind` (` */
    public static final Class<LivingDamagePre> LIVINGDAMAGEPRE = LivingDamagePre.class;
    /** A mob or server player is about to die (NeoForge's `LivingDeathEvent`, vanilla's `LivingEntity.die`) */
    public static final Class<LivingDeath> LIVINGDEATH = LivingDeath.class;
    /** `living_death_message` is asked for the death message a tamed mob sends its owner (`TamableAnimal.di */
    public static final Class<LivingDeathMessage> LIVINGDEATHMESSAGE = LivingDeathMessage.class;
    /** A mob or server player's death has finished (Fabric's `ServerLivingEntityEvents.AFTER_DEATH`, vanill */
    public static final Class<LivingDeathPost> LIVINGDEATHPOST = LivingDeathPost.class;
    /** A death protection held somewhere other than the hands, asked in `LivingEntity.checkTotemDeathProtec */
    public static final Class<LivingDeathProtection> LIVINGDEATHPROTECTION = LivingDeathProtection.class;
    /** A mob is about to destroy a block (NeoForge's `LivingDestroyBlockEvent`): a wither breaking blocks a */
    public static final Class<LivingDestroyBlock> LIVINGDESTROYBLOCK = LivingDestroyBlock.class;
    /** Not `loot_drops`: that is the loot-modifier step, which edits the stacks a table rolled (blocks, she */
    public static final Class<LivingDrops> LIVINGDROPS = LivingDrops.class;
    /** A dying mob `entity` of `kind` is about to roll its drop chance for the item `stack` in `slot` (`Mob */
    public static final Class<GetEquipmentDropChance> GETEQUIPMENTDROPCHANCE = GetEquipmentDropChance.class;
    /** An entity that can't breathe and has no air (`LivingDrownEvent`, posted from `LivingEntity.baseTick` */
    public static final Class<LivingDrown> LIVINGDROWN = LivingDrown.class;
    /** NeoForge's `LivingEntityUseItemEvent.Finish`: `entity`'s use of `stack` in `hand` ran its time (`Liv */
    public static final Class<LivingEntityUseItemFinish> LIVINGENTITYUSEITEMFINISH = LivingEntityUseItemFinish.class;
    /** NeoForge's `LivingEntityUseItemEvent.Start`: `entity` starts using `stack` in `hand` (`LivingEntity. */
    public static final Class<LivingEntityUseItemStart> LIVINGENTITYUSEITEMSTART = LivingEntityUseItemStart.class;
    /** NeoForge's `LivingEntityUseItemEvent.Stop`: `entity` lets go of `stack` in `hand` before its use ran */
    public static final Class<LivingEntityUseItemStop> LIVINGENTITYUSEITEMSTOP = LivingEntityUseItemStop.class;
    /** Each living tick that `entity` may still use `stack` in `hand`. `entity` is as in `living_entity_use */
    public static final Class<LivingEntityUseItemTick> LIVINGENTITYUSEITEMTICK = LivingEntityUseItemTick.class;
    /** A mob's, an armor stand's or a player's equipment slot took a different stack (NeoForge's `LivingEqu */
    public static final Class<LivingEquipmentChange> LIVINGEQUIPMENTCHANGE = LivingEquipmentChange.class;
    /** A dying mob or player `entity` of `kind` is about to drop `original` points of experience; the vanil */
    public static final Class<LivingExperienceDrop> LIVINGEXPERIENCEDROP = LivingExperienceDrop.class;
    /** A living entity is about to handle a fall (`LivingFallEvent`). Mods may change the distance and dama */
    public static final Class<LivingFall> LIVINGFALL = LivingFall.class;
    /** `LivingEntity.getProjectile(weapon)` (NeoForge's `LivingGetProjectileEvent`) for a player (`player`  */
    public static final Class<LivingGetProjectile> LIVINGGETPROJECTILE = LivingGetProjectile.class;
    /** A living entity is about to heal (NeoForge's `LivingHealEvent`, posted at the start of `LivingEntity */
    public static final Class<LivingHeal> LIVINGHEAL = LivingHeal.class;
    /** NeoForge's `LivingIncomingDamageEvent`: `LivingEntity.hurtServer`, past its guards (an invulnerable  */
    public static final Class<LivingIncomingDamage> LIVINGINCOMINGDAMAGE = LivingIncomingDamage.class;
    /** A living entity jumped (`LivingEvent.LivingJumpEvent`): `entity` of `kind` (`minecraft:player`, `min */
    public static final Class<LivingJump> LIVINGJUMP = LivingJump.class;
    /** NeoForge's `LivingKnockBackEvent`: `LivingEntity.knockback` is about to push entity `entity` of type */
    public static final Class<LivingKnockback> LIVINGKNOCKBACK = LivingKnockback.class;
    /** A living model has been posed (vanilla's RETURN of `EntityModel.setupAnim`; NeoForge has no event th */
    public static final Class<LivingModelPosed> LIVINGMODELPOSED = LivingModelPosed.class;
    /** A living entity's jump power (`LivingEntity.getJumpPower`: jump strength attribute, block jump facto */
    public static final Class<LivingJumpPower> LIVINGJUMPPOWER = LivingJumpPower.class;
    /** A living entity's movement speed (`LivingEntity.getSpeed`) is about to drive its travel on the groun */
    public static final Class<LivingSpeed> LIVINGSPEED = LivingSpeed.class;
    /** A living entity's airborne acceleration (`LivingEntity.getFlyingSpeed`) is about to be used by its t */
    public static final Class<LivingFlyingSpeed> LIVINGFLYINGSPEED = LivingFlyingSpeed.class;
    /** NeoForge's `LivingShieldBlockEvent`: entity `entity` of type `kind` (`minecraft:player`, `minecraft: */
    public static final Class<LivingShieldBlock> LIVINGSHIELDBLOCK = LivingShieldBlock.class;
    /** Movement phase 2 (Travel start, `LivingEntity.travel` branch pick): before the `Player.travel` branc */
    public static final Class<LivingTravel> LIVINGTRAVEL = LivingTravel.class;
    /** Movement phase 4 (after the branch's move, before drag and gravity): a `LivingEntity.travel` branch  */
    public static final Class<LivingTravelMoved> LIVINGTRAVELMOVED = LivingTravelMoved.class;
    /** NeoForge's `LivingUseTotemEvent` at `LivingEntity.checkTotemDeathProtection`. Fires for each eligibl */
    public static final Class<LivingUseTotem> LIVINGUSETOTEM = LivingUseTotem.class;
    /** How visible `entity` is to `looking` (NeoForge's `LivingVisibilityEvent`, last in `LivingEntity.getV */
    public static final Class<LivingVisibility> LIVINGVISIBILITY = LivingVisibility.class;
    /** A block broke or a mob died, and `drops` are the items about to drop, in the order they drop: what t */
    public static final Class<LootDrops> LOOTDROPS = LootDrops.class;
    /** A native mod's hook point (docs/modding/src/how-to/native-mods.md), declared in `hooks/*.rs` with th */
    public static final Class<LootTableLoad> LOOTTABLELOAD = LootTableLoad.class;
    /** Whether an open trapdoor above the block state this part is attached to climbs like a ladder (`IBloc */
    public static final Class<MakesOpenTrapdoorAboveClimbable> MAKESOPENTRAPDOORABOVECLIMBABLE = MakesOpenTrapdoorAboveClimbable.class;
    /** NeoForge's `IItemExtension.makesPiglinsNeutral`: does `stack`, worn by `wearer`, keep calm piglins f */
    public static final Class<MakesPiglinsNeutral> MAKESPIGLINSNEUTRAL = MakesPiglinsNeutral.class;
    /** The map colour the block `state` at `pos` in `dimension` shows on a map (`IBlockExtension.getMapColo */
    public static final Class<MapColor> MAPCOLOR = MapColor.class;
    /** The map decoration types a mod adds (NeoForge's `RegisterEvent` for `Registries.MAP_DECORATION_TYPE` */
    public static final Class<MapDecorationTypes> MAPDECORATIONTYPES = MapDecorationTypes.class;
    /** Icons a mod puts on map `map` each time it is drawn: held, in an item frame or on the cartography ta */
    public static final Class<MapDecorations> MAPDECORATIONS = MapDecorations.class;
    /** `VegetationBlock.mayPlaceOn` for the plant `state` on `ground` at `ground_pos`. The plant inherits v */
    public static final Class<MayPlaceOn> MAYPLACEON = MayPlaceOn.class;
    /** A player pressed a mod menu's button (`clickMenuButton`), on the server. `subject` lends sequential  */
    public static final Class<MenuButton> MENUBUTTON = MenuButton.class;
    /** Whether this menu's owner accepts a button id before `menu_button` runs. The owner chooses the ids f */
    public static final Class<MenuButtonValid> MENUBUTTONVALID = MenuButtonValid.class;
    /** A click in `menu`, before its default action (`ServerGamePacketListenerImpl.handleContainerClick`, ` */
    public static final Class<MenuClicked> MENUCLICKED = MenuClicked.class;
    /** Block `block` at `pos` opens its mod menu type `menu` for server player `player`: set `data` to hand */
    public static final Class<MenuExtraData> MENUEXTRADATA = MenuExtraData.class;
    /** Containers exposed by linked slots of server player `player`'s open mod menu `menu` (`namespace:path */
    public static final Class<MenuLinks> MENULINKS = MenuLinks.class;
    /** Whether a double click's gather ("pick all", `PICKUP_ALL`) may take from a slot of a registered mod  */
    public static final Class<MenuPickAll> MENUPICKALL = MenuPickAll.class;
    /** A player shift-clicked slot `slot` of the menu of the mod block entity (`AbstractContainerMenu.quick */
    public static final Class<MenuQuickMove> MENUQUICKMOVE = MenuQuickMove.class;
    /** A menu's owner teardown (`AbstractContainerMenu.removed`): the player closed it, walked out of reach */
    public static final Class<MenuRemoved> MENUREMOVED = MenuRemoved.class;
    /** The non-result slots of an open mod menu of type `menu` changed on the server, so its outputs can fo */
    public static final Class<MenuSlotChanged> MENUSLOTCHANGED = MenuSlotChanged.class;
    /** Slot placement, pickup and stack limits for registered vanilla and mod menus; mounts use `sunrise:mo */
    public static final Class<MenuSlotRules> MENUSLOTRULES = MenuSlotRules.class;
    /** A player took a stack out of slot `slot` of the mod menu type `menu` (`Slot.onTake`), on the server: */
    public static final Class<MenuSlotTake> MENUSLOTTAKE = MenuSlotTake.class;
    /** Whether a player's mod menu stays open (`AbstractContainerMenu.stillValid`). Asked on the server eac */
    public static final Class<MenuStillValid> MENUSTILLVALID = MenuStillValid.class;
    /** A recipe viewer's "+" on a mod menu (JEI's `IRecipeTransferHandler`): move one set of `recipe`'s ing */
    public static final Class<MenuTransfer> MENUTRANSFER = MenuTransfer.class;
    /** A minecart passed over a rail block state this part is attached to (the moment `AbstractMinecart` ca */
    public static final Class<MinecartPass> MINECARTPASS = MinecartPass.class;
    /** A structure template is about to place the block `state` at `pos` mirrored by `mirror` (vanilla's `B */
    public static final Class<Mirror> MIRROR = Mirror.class;
    /** NeoForge's `MobDespawnEvent`: the mob `mob` (of type `kind`, at `pos`) is about to run `Mob.checkDes */
    public static final Class<MobDespawn> MOBDESPAWN = MobDespawn.class;
    /** NeoForge's `MobEffectEvent.Applicable`, vanilla's `LivingEntity.canBeAffected`: asked wherever the g */
    public static final Class<MobEffectApplicable> MOBEFFECTAPPLICABLE = MobEffectApplicable.class;
    /** NeoForge's `MobEffectEvent.Added`, vanilla's `LivingEntity.addEffect`: fired for every eligible effe */
    public static final Class<MobEffectAdded> MOBEFFECTADDED = MobEffectAdded.class;
    /** NeoForge's `MobEffectEvent.Expired`, vanilla `LivingEntity.tickEffects`: the resolved `EffectKey` `e */
    public static final Class<MobEffectExpired> MOBEFFECTEXPIRED = MobEffectExpired.class;
    /** NeoForge's `MobEffectEvent.Remove`, vanilla `LivingEntity.removeEffect`: the resolved `EffectKey` `e */
    public static final Class<MobEffectRemove> MOBEFFECTREMOVE = MobEffectRemove.class;
    /** NeoForge's `MobSpawnEvent.SpawnPlacementCheck`: may the entity type `kind` spawn at `pos` in `level` */
    public static final Class<MobSpawnPlacementCheck> MOBSPAWNPLACEMENTCHECK = MobSpawnPlacementCheck.class;
    /** NeoForge's `MobSpawnEvent.PositionCheck`: may this mob stand at `pos` in `level`? `Default` runs its */
    public static final Class<MobSpawnPositionCheck> MOBSPAWNPOSITIONCHECK = MobSpawnPositionCheck.class;
    /** A slime, magma cube or sulfur cube is dying and about to split into smaller ones (NeoForge's `MobSpl */
    public static final Class<MobSplit> MOBSPLIT = MobSplit.class;
    /** The number of players with the mod container at `pos` of `dimension` open went from `previous` to `v */
    public static final Class<ModContainerViewers> MODCONTAINERVIEWERS = ModContainerViewers.class;
    /** A saved mod list (code and content mods) was read while opening a world. Fires when a nonempty list  */
    public static final Class<ModMismatch> MODMISMATCH = ModMismatch.class;
    /** Every model of a resource load is baked and published (`ModelEvent.BakingCompleted`): the block and  */
    public static final Class<ModelBakingCompleted> MODELBAKINGCOMPLETED = ModelBakingCompleted.class;
    /** NeoForge 26.3's ModifyDefaultComponentsEvent: set or remove entries in `components`, the default com */
    public static final Class<ModifyDefaultComponents> MODIFYDEFAULTCOMPONENTS = ModifyDefaultComponents.class;
    /** Farmland at `pos` is about to change moisture from `from` to `to`. Set `cancel` to keep its old mois */
    public static final Class<MoistureChange> MOISTURECHANGE = MoistureChange.class;
    /** An accepted raw button event finished dispatch, including a screen handler's early return. */
    public static final Class<MouseButtonPost> MOUSEBUTTONPOST = MouseButtonPost.class;
    /** Raw mouse button input on any screen, before dispatch; cancel skips dispatch and Post. Button/modifi */
    public static final Class<MouseButtonPre> MOUSEBUTTONPRE = MouseButtonPre.class;
    /** Gameplay scrolling after accumulation, before hotbar/spectator handling. `scroll` is scaled x/y, `ac */
    public static final Class<MouseScrolling> MOUSESCROLLING = MouseScrolling.class;
    /** Lends the local player's sampled [`MovementInput`] after sampling, before auto-jump and sprint decis */
    public static final Class<MovementInputUpdate> MOVEMENTINPUTUPDATE = MovementInputUpdate.class;
    /**  */
    public static final Class<MuffleSoundsNote> MUFFLESOUNDSNOTE = MuffleSoundsNote.class;
    /** Choose this client's music, once a client tick: `music` and `volume` hold what vanilla chose (`Minec */
    public static final Class<Music> MUSIC = Music.class;
    /** The tracks to play over (or instead of) the music on this client, asked once a client tick: push a ` */
    public static final Class<MusicLayers> MUSICLAYERS = MusicLayers.class;
    /** `BlockItem.mustSurvive`: whether placing this item must pass the block's `can_survive` predicate in  */
    public static final Class<MustSurvive> MUSTSURVIVE = MustSurvive.class;
    /** A player is tuning a note block on the authoritative server, not in client prediction. `context` giv */
    public static final Class<NoteBlockChange> NOTEBLOCKCHANGE = NoteBlockChange.class;
    /** Possible natural spawns at a server position (NeoForge's `LevelEvent.PotentialSpawns`, `NaturalSpawn */
    public static final Class<PotentialSpawns> POTENTIALSPAWNS = PotentialSpawns.class;
    /** A village siege found a spawn position on the server. Set `canceled` to stop the siege. There is one */
    public static final Class<VillageSiege> VILLAGESIEGE = VillageSiege.class;
    /** An authoritative server is about to deliver `neighborChanged`. State and block IDs are valid in this */
    public static final Class<NeighborChanged> NEIGHBORCHANGED = NeighborChanged.class;
    /** The block at `pos` (`state`) is about to tell its neighbours it changed (NeoForge's `BlockEvent.Neig */
    public static final Class<NeighborNotify> NEIGHBORNOTIFY = NeighborNotify.class;
    /** The note block at `pos` is about to play (NeoForge's `NoteBlockEvent.Play`, in `NoteBlock.playNote`) */
    public static final Class<NoteBlockPlay> NOTEBLOCKPLAY = NoteBlockPlay.class;
    /**  */
    public static final Class<Prepare> PREPARE = Prepare.class;
    /**  */
    public static final Class<General> GENERAL = General.class;
    /**  */
    public static final Class<Capabilities> CAPABILITIES = Capabilities.class;
    /**  */
    public static final Class<WorldEdits> WORLDEDITS = WorldEdits.class;
    /** An explosion destroys this block, before removal and while its live block entity is readable. Writes */
    public static final Class<OnBlockExploded> ONBLOCKEXPLODED = OnBlockExploded.class;
    /** `BlockItemExtension.onBlockPlacedBy`: the selected block has been placed, its final block state and  */
    public static final Class<OnBlockPlacedBy> ONBLOCKPLACEDBY = OnBlockPlacedBy.class;
    /** A write through `Level.setBlock` held and the block at `pos` changed from `old` to `new` (`IBlockExt */
    public static final Class<OnBlockStateChange> ONBLOCKSTATECHANGE = OnBlockStateChange.class;
    /** On an authoritative server, a neighbour of fire passed its burn roll. `state` is still at `pos`; `fa */
    public static final Class<OnCaughtFire> ONCAUGHTFIRE = OnCaughtFire.class;
    /** The chunk holding this mod block entity is unloading (`IBlockEntityExtension.onChunkUnloaded`): told */
    public static final Class<OnChunkUnloaded> ONCHUNKUNLOADED = OnChunkUnloaded.class;
    /** A player removes the block `state` at `pos` (`IBlockExtension.onDestroyedByPlayer`, called from NeoF */
    public static final Class<OnDestroyedByPlayer> ONDESTROYEDBYPLAYER = OnDestroyedByPlayer.class;
    /** On an authoritative server, a piston's move destroys the block `state` at `pos` (`IBlockExtension.on */
    public static final Class<OnDestroyedByPushReaction> ONDESTROYEDBYPUSHREACTION = OnDestroyedByPushReaction.class;
    /** `IItemExtension.onDroppedByPlayer`: `player` (the acting player's handle) pressed the drop key on `s */
    public static final Class<OnDroppedByPlayer> ONDROPPEDBYPLAYER = OnDroppedByPlayer.class;
    /** `MobEffect.applyEffectTick`: the content mod's resolved `EffectKey` `effect` acts on `entity` in `di */
    public static final Class<ApplyEffectTick> APPLYEFFECTTICK = ApplyEffectTick.class;
    /** `MobEffect.onEffectAdded`: called on the [`MobEffectPart`]s attached to the mod effect `effect` afte */
    public static final Class<OnEffectAdded> ONEFFECTADDED = OnEffectAdded.class;
    /** `IItemExtension.onEntityItemUpdate`: each tick of a dropped item entity, before the entity's own tic */
    public static final Class<OnEntityItemUpdate> ONENTITYITEMUPDATE = OnEntityItemUpdate.class;
    /** `IItemExtension.onItemUseFirst`: the held item's first say on a click on a block, on both logical si */
    public static final Class<OnItemUseFirst> ONITEMUSEFIRST = OnItemUseFirst.class;
    /** A neighbouring block entity changed, was created or removed. Vanilla comparator processing runs firs */
    public static final Class<OnNeighborChange> ONNEIGHBORCHANGE = OnNeighborChange.class;
    /** Shears `entity` (NeoForge's `IShearable.onSheared`): called on the part whose [`EntityPart::is_shear */
    public static final Class<OnSheared> ONSHEARED = OnSheared.class;
    /** NeoForge's `IItemExtension.onStopUsing`: the use of `stack` by `entity` (a player's id or a mob's) i */
    public static final Class<OnStopUsing> ONSTOPUSING = OnStopUsing.class;
    /** A trunk placer is about to place the block under its trunk at `pos`, where the soil `state` this par */
    public static final Class<OnTreeGrow> ONTREEGROW = OnTreeGrow.class;
    /** `Item.onUseTick` of `stack`, used by `entity` with `remaining` ticks left, always above 0: what a mo */
    public static final Class<OnUseTick> ONUSETICK = OnUseTick.class;
    /**  */
    public static final Class<OpenChat> OPENCHAT = OpenChat.class;
    /** `event` happened on mod `mod_id`'s panel (`native_panel_items`): the player's click, key or edit, or */
    public static final Class<PanelEvent> PANELEVENT = PanelEvent.class;
    /** `BonemealableBlock.performBonemeal` for a block that answered `is_valid_bonemeal_target` and whose ` */
    public static final Class<PerformBonemeal> PERFORMBONEMEAL = PerformBonemeal.class;
    /** NeoForge's `PermissionsChangedEvent`: the operator list is about to give player `player` (`name`) th */
    public static final Class<PermissionsChanged> PERMISSIONSCHANGED = PermissionsChanged.class;
    /** Before `player` picks up `orb` in `dimension` (`ExperienceOrb.playerTouch`, NeoForge's `PlayerXpEven */
    public static final Class<PickupXp> PICKUPXP = PickupXp.class;
    /** Whether a piston carries your block `state` at `pos` with its block entity: asked at the last step o */
    public static final Class<PistonCarriesBlockEntity> PISTONCARRIESBLOCKENTITY = PistonCarriesBlockEntity.class;
    /** On an authoritative server, the piston at `piston` is about to push the blocks at `push` one step `d */
    public static final Class<PistonPre> PISTONPRE = PistonPre.class;
    /** On an authoritative server, the piston at `piston` pushed the blocks at `push` one step `direction`  */
    public static final Class<PistonPost> PISTONPOST = PistonPost.class;
    /** Resolve a state's piston reaction at load and reload on both sides. None keeps the properties' react */
    public static final Class<PistonPushReaction> PISTONPUSHREACTION = PistonPushReaction.class;
    /** `LiquidBlockContainer.placeLiquid`, before the template fills `state` at `pos`. A bucket supplies a  */
    public static final Class<PlaceLiquid> PLACELIQUID = PlaceLiquid.class;
    /** `BlockItem.updatePlacementContext`: replace `context` before selecting the block's placement state,  */
    public static final Class<PlacementContext> PLACEMENTCONTEXT = PlacementContext.class;
    /** Asked before the client plays a block's break sound: level event 2001, which a server sends for a br */
    public static final Class<PlayBreakSound> PLAYBREAKSOUND = PlayBreakSound.class;
    /** Asked before a mining hit sound, including the initial hit, every fourth breaking tick, and the leve */
    public static final Class<PlayHitSound> PLAYHITSOUND = PlayHitSound.class;
    /** A server player completed an advancement, after progress was recorded. */
    public static final Class<PlayerAdvancementDone> PLAYERADVANCEMENTDONE = PlayerAdvancementDone.class;
    /** A criterion of a server player's advancement was granted or revoked, after its progress changed and  */
    public static final Class<PlayerAdvancementProgress> PLAYERADVANCEMENTPROGRESS = PlayerAdvancementProgress.class;
    /** A guest's arm swing was handled by the server. `hand` is `mainhand`. Server-side. */
    public static final Class<PlayerArmSwing> PLAYERARMSWING = PlayerArmSwing.class;
    /** A server player reset their attack strength by swinging (`handlePunch`). The swing and reset have al */
    public static final Class<PlayerAttackCooldownReset> PLAYERATTACKCOOLDOWNRESET = PlayerAttackCooldownReset.class;
    /** A server player is about to enter a bed after the sleep checks pass. Set `cancel` to keep them out.  */
    public static final Class<PlayerBedEnter> PLAYERBEDENTER = PlayerBedEnter.class;
    /** `PlayerWakeUpEvent`: a server player is getting out of the bed at `pos` (`Player.stopSleepInBed`), h */
    public static final Class<PlayerBedLeave> PLAYERBEDLEAVE = PlayerBedLeave.class;
    /**  */
    public static final Class<PlayerBots> PLAYERBOTS = PlayerBots.class;
    /** A player's destroy speed for the block at `pos` may be changed or canceled. A client without this mo */
    public static final Class<PlayerBreakSpeed> PLAYERBREAKSPEED = PlayerBreakSpeed.class;
    /** A server player took `stack` from a brewing stand bottle slot (`BrewingStandMenu.PotionSlot.onTake`) */
    public static final Class<PlayerBrewedPotion> PLAYERBREWEDPOTION = PlayerBrewedPotion.class;
    /** A server player caught a mob in a bucket, after it was removed and the filled bucket was given. Serv */
    public static final Class<PlayerBucketEntity> PLAYERBUCKETENTITY = PlayerBucketEntity.class;
    /** A server player selected a bundle item in `slot` at `index`. The guest's state is not swapped in dur */
    public static final Class<PlayerBundleItemSelect> PLAYERBUNDLEITEMSELECT = PlayerBundleItemSelect.class;
    /** A server player changed a beacon's selected effects, after they were stored. Each selected effect is */
    public static final Class<PlayerChangeBeaconEffect> PLAYERCHANGEBEACONEFFECT = PlayerChangeBeaconEffect.class;
    /** `player` (`name`) changed dimension (NeoForge's `PlayerChangedDimensionEvent`): `from` and `to` are  */
    public static final Class<PlayerChangedDimension> PLAYERCHANGEDDIMENSION = PlayerChangedDimension.class;
    /**  */
    public static final Class<PlayerClientBrandNote0> PLAYERCLIENTBRANDNOTE0 = PlayerClientBrandNote0.class;
    /** A server player finished loading the world around them after joining, respawning or changing dimensi */
    public static final Class<PlayerClientLoadedWorld> PLAYERCLIENTLOADEDWORLD = PlayerClientLoadedWorld.class;
    /** A player's data was copied to their new player (NeoForge's `PlayerEvent.Clone`, from `ServerPlayer.r */
    public static final Class<PlayerClone> PLAYERCLONE = PlayerClone.class;
    /** A command a player typed (NeoForge's `CommandEvent`, before `Commands.performCommand` runs it), with */
    public static final Class<PlayerCommand> PLAYERCOMMAND = PlayerCommand.class;
    /** Filter the command tree just before it is sent to a live server player, including on join, on respaw */
    public static final Class<PlayerCommandsSent> PLAYERCOMMANDSSENT = PlayerCommandsSent.class;
    /** `player` closed the `menu_type` that `player_container_open` told of (NeoForge's `PlayerContainerEve */
    public static final Class<PlayerContainerClose> PLAYERCONTAINERCLOSE = PlayerContainerClose.class;
    /** `player` (`name`) opened a menu (NeoForge's `PlayerContainerEvent.Open`, posted when `ServerPlayer.o */
    public static final Class<PlayerContainerOpen> PLAYERCONTAINEROPEN = PlayerContainerOpen.class;
    /** A server player has slept for 100 ticks in a bed and now counts as deeply asleep for the night-skip  */
    public static final Class<PlayerDeepSleep> PLAYERDEEPSLEEP = PlayerDeepSleep.class;
    /** The player's item was used up or broke. `original` is the complete stack before the use or durabilit */
    public static final Class<PlayerDestroyItem> PLAYERDESTROYITEM = PlayerDestroyItem.class;
    /** A player's break removed the block `state` from `pos`: the `Block.destroy(level, pos, state)` call ` */
    public static final Class<PlayerDestroyedBlock> PLAYERDESTROYEDBLOCK = PlayerDestroyedBlock.class;
    /** A server player's book edit or signing packet is about to be applied. `pages` is its page count; `si */
    public static final Class<PlayerEditBook> PLAYEREDITBOOK = PlayerEditBook.class;
    /** A server player threw an egg, after its projectile was launched and the use was applied. Server-side */
    public static final Class<PlayerEggThrow> PLAYEREGGTHROW = PlayerEggThrow.class;
    /** A server player used a firework rocket to boost while gliding, after the rocket was launched and con */
    public static final Class<PlayerElytraBoost> PLAYERELYTRABOOST = PlayerElytraBoost.class;
    /** A server player enchanted `item` at an enchanting table (`EnchantmentMenu.clickMenuButton`): `enchan */
    public static final Class<PlayerEnchantItem> PLAYERENCHANTITEM = PlayerEnchantItem.class;
    /** A server player's XP orb pickup cooldown changed to `ticks`. It is reported after the value changes. */
    public static final Class<PlayerExpCooldownChange> PLAYEREXPCOOLDOWNCHANGE = PlayerExpCooldownChange.class;
    /** A server player's fishing rod, with `state`: 0 the cast (`FishingRodItem.use` throwing the bobber),  */
    public static final Class<PlayerFish> PLAYERFISH = PlayerFish.class;
    /** A server player put a plant into a flower pot, after the potted block state was stored and the item  */
    public static final Class<PlayerFlowerPotManipulate> PLAYERFLOWERPOTMANIPULATE = PlayerFlowerPotManipulate.class;
    /** NeoForge's `PlayerFlyableFallEvent`: server player `player` (`name`) landed after falling `distance` */
    public static final Class<PlayerFlyableFall> PLAYERFLYABLEFALL = PlayerFlyableFall.class;
    /** A server player's game mode is about to change (NeoForge's `PlayerChangeGameModeEvent`): from `from` */
    public static final Class<PlayerGameModeChanged> PLAYERGAMEMODECHANGED = PlayerGameModeChanged.class;
    /** A login or allowed transfer reached the server, after the transfer and network protocol checks and b */
    public static final Class<PlayerHandshake> PLAYERHANDSHAKE = PlayerHandshake.class;
    /** A player's ability to harvest the block at `pos` may be changed. */
    public static final Class<PlayerHarvestCheck> PLAYERHARVESTCHECK = PlayerHarvestCheck.class;
    /** Which hearts the local player's health bar draws this frame (NeoForge's `PlayerHeartTypeEvent`, from */
    public static final Class<PlayerHeartType> PLAYERHEARTTYPE = PlayerHeartType.class;
    /** A guest sent the server's current `PlayerInput` flags, after they were applied to the hub. The guest */
    public static final Class<PlayerInput> PLAYERINPUT = PlayerInput.class;
    /** A server player inserted a book into a lectern, after the block entity and inventory changed. `book` */
    public static final Class<PlayerInsertLecternBook> PLAYERINSERTLECTERNBOOK = PlayerInsertLecternBook.class;
    /** `player_inventory_changed(player, stacks)`: a server player's inventory changed, at the moment vanil */
    public static final Class<PlayerInventoryChanged> PLAYERINVENTORYCHANGED = PlayerInventoryChanged.class;
    /**  */
    public static final Class<PlayerInventoryOpsNote0> PLAYERINVENTORYOPSNOTE0 = PlayerInventoryOpsNote0.class;
    /** An item cooldown is about to start for a server player. `item` is the item id and `ticks` its durati */
    public static final Class<PlayerItemCooldown> PLAYERITEMCOOLDOWN = PlayerItemCooldown.class;
    /** A server player changed an item frame after its contents or rotation changed. `action` is `put`, `ro */
    public static final Class<PlayerItemFrameChange> PLAYERITEMFRAMECHANGE = PlayerItemFrameChange.class;
    /** Mending repaired a server player's item with experience from an orb. `repair` is durability restored */
    public static final Class<PlayerItemMend> PLAYERITEMMEND = PlayerItemMend.class;
    /** `PlayerEvent.ItemSmithedEvent`: a server player took `result` from a smithing table (`SmithingMenu.o */
    public static final Class<PlayerItemSmithed> PLAYERITEMSMITHED = PlayerItemSmithed.class;
    /** A network or fake guest was kicked, after the hub recorded the rendered `reason`. The guest's state  */
    public static final Class<PlayerKicked> PLAYERKICKED = PlayerKicked.class;
    /** A server player changed the page of a lectern, after its page and redstone pulse changed. `page` is  */
    public static final Class<PlayerLecternPageChange> PLAYERLECTERNPAGECHANGE = PlayerLecternPageChange.class;
    /** A server player's experience level actually changed. A signed point grant reports once after it fini */
    public static final Class<PlayerLevelChange> PLAYERLEVELCHANGE = PlayerLevelChange.class;
    /** A player was loaded from the world's save (NeoForge's `PlayerEvent.LoadFromFile`, `PlayerList.loadPl */
    public static final Class<PlayerLoadFromFile> PLAYERLOADFROMFILE = PlayerLoadFromFile.class;
    /** `player` (`name`) joined the game (NeoForge's `PlayerLoggedInEvent`): placed in the world and listed */
    public static final Class<PlayerLoggedIn> PLAYERLOGGEDIN = PlayerLoggedIn.class;
    /** `player` (`name`) left the game (NeoForge's `PlayerLoggedOutEvent`), by any path: a lost connection, */
    public static final Class<PlayerLoggedOut> PLAYERLOGGEDOUT = PlayerLoggedOut.class;
    /** A player whose login the server has accepted (NeoForge's `PlayerNegotiationEvent` stage): the name,  */
    public static final Class<PlayerLogin> PLAYERLOGIN = PlayerLogin.class;
    /** The properties of an admitted login's profile, before `LoginFinished` sends them (`ServerLoginPacket */
    public static final Class<PlayerLoginProfile> PLAYERLOGINPROFILE = PlayerLoginProfile.class;
    /** A server player selected a loom pattern, after the loom menu accepted the button. `pattern` is the z */
    public static final Class<PlayerLoomPatternSelect> PLAYERLOOMPATTERNSELECT = PlayerLoomPatternSelect.class;
    /** A server player filled an empty map, after the filled map and its saved data were created. Server-si */
    public static final Class<PlayerMapFilled> PLAYERMAPFILLED = PlayerMapFilled.class;
    /** A player's movement report is about to be applied: they would move from `from` to `to`, or turn from */
    public static final Class<PlayerMove> PLAYERMOVE = PlayerMove.class;
    /** A server player named a mob with a name tag, after its name and persistence changed and the tag was  */
    public static final Class<PlayerNameEntity> PLAYERNAMEENTITY = PlayerNameEntity.class;
    /** A player's display name was formatted. Replace `displayname` to change it. Both sides: `context.side */
    public static final Class<PlayerNameFormat> PLAYERNAMEFORMAT = PlayerNameFormat.class;
    /** A server player opened a sign for editing, after the editor state was made. `front` selects the fron */
    public static final Class<PlayerOpenSign> PLAYEROPENSIGN = PlayerOpenSign.class;
    /** `player`'s client crossed `passage` (#3775), one of the player's level's, from `from` (its feet befo */
    public static final Class<PlayerPassageCross> PLAYERPASSAGECROSS = PlayerPassageCross.class;
    /** A server player picked an item from a block or entity, before it enters the hotbar. `pos` is zero fo */
    public static final Class<PlayerPickItem> PLAYERPICKITEM = PlayerPickItem.class;
    /** A server player picked up an arrow after it was removed and its pickup was applied. `item` is the ar */
    public static final Class<PlayerPickupArrow> PLAYERPICKUPARROW = PlayerPickupArrow.class;
    /** A connected `player` sent a play-phase pong (`ServerCommonPacketListenerImpl.handlePong`). Runs on t */
    public static final Class<PlayerPong> PLAYERPONG = PlayerPong.class;
    /** A server player clicked a known, placeable recipe in their current recipe book. Runs after display,  */
    public static final Class<PlayerRecipeBookClick> PLAYERRECIPEBOOKCLICK = PlayerRecipeBookClick.class;
    /** A server player's authoritative recipe book pair changed. `book` is a typed RecipeBookIdentity, neve */
    public static final Class<PlayerRecipeBookSettingsChange> PLAYERRECIPEBOOKSETTINGSCHANGE = PlayerRecipeBookSettingsChange.class;
    /** A recipe is about to be unlocked for a server player. Set `cancel` to keep it locked. The player's s */
    public static final Class<PlayerRecipeDiscovered> PLAYERRECIPEDISCOVERED = PlayerRecipeDiscovered.class;
    /** `PlayerRespawnPositionEvent`: where `player` respawns, once the server has found it: the bed or anch */
    public static final Class<PlayerRespawnPosition> PLAYERRESPAWNPOSITION = PlayerRespawnPosition.class;
    /** `player` (`name`) respawned (NeoForge's `PlayerRespawnEvent`): at the end of `PlayerList.respawn`, a */
    public static final Class<PlayerRespawned> PLAYERRESPAWNED = PlayerRespawned.class;
    /** A server player launched with a riptide trident, after the velocity, spin attack and grounded lift h */
    public static final Class<PlayerRiptide> PLAYERRIPTIDE = PlayerRiptide.class;
    /** A player was saved to the world's store (NeoForge's `PlayerEvent.SaveToFile`, `PlayerList.save`): wh */
    public static final Class<PlayerSaveToFile> PLAYERSAVETOFILE = PlayerSaveToFile.class;
    /** NeoForge's `PlayerSetSpawnEvent`: a server player's respawn point is about to be set (`ServerPlayer. */
    public static final Class<PlayerSetSpawn> PLAYERSETSPAWN = PlayerSetSpawn.class;
    /** A player shearing a mob is about to do so. Set `cancel` to leave the mob and shears unchanged. The g */
    public static final Class<PlayerShearEntity> PLAYERSHEARENTITY = PlayerShearEntity.class;
    /** A server player's shield was disabled by a blocked melee hit. The shield cooldown is set immediately */
    public static final Class<PlayerShieldDisable> PLAYERSHIELDDISABLE = PlayerShieldDisable.class;
    /** `PlayerSpawnPhantomsEvent`: the phantom spawner is about to decide whether to try a spawn near a non */
    public static final Class<PlayerSpawnPhantoms> PLAYERSPAWNPHANTOMS = PlayerSpawnPhantoms.class;
    /** A server player's sprint started or stopped: their client sent `START_SPRINTING` or `STOP_SPRINTING` */
    public static final Class<PlayerSprint> PLAYERSPRINT = PlayerSprint.class;
    /** A server player started spectating `entity_id`, after their camera moved to it (`ServerPlayer.setCam */
    public static final Class<PlayerStartSpectatingEntity> PLAYERSTARTSPECTATINGENTITY = PlayerStartSpectatingEntity.class;
    /** A client started tracking an entity (NeoForge's `PlayerEvent.StartTracking`, posted at the end of `S */
    public static final Class<PlayerStartTracking> PLAYERSTARTTRACKING = PlayerStartTracking.class;
    /** A statistic is about to be awarded to a server player, before its count and scoreboard criteria chan */
    public static final Class<PlayerStatAward> PLAYERSTATAWARD = PlayerStatAward.class;
    /**  */
    public static final Class<PlayerStatsNote0> PLAYERSTATSNOTE0 = PlayerStatsNote0.class;
    /** The player's crouch edge backoff (`Player.maybeBackOffFromEdge`) asks whether the player is staying  */
    public static final Class<PlayerStaysOnGroundSurface> PLAYERSTAYSONGROUNDSURFACE = PlayerStaysOnGroundSurface.class;
    /** A server player selected a stonecutter recipe, after the menu accepted its button. `recipe` is the z */
    public static final Class<PlayerStonecutterRecipeSelect> PLAYERSTONECUTTERRECIPESELECT = PlayerStonecutterRecipeSelect.class;
    /** A server player stopped spectating `entity_id`, after their camera returned to the player. */
    public static final Class<PlayerStopSpectatingEntity> PLAYERSTOPSPECTATINGENTITY = PlayerStopSpectatingEntity.class;
    /** A client stopped tracking an entity (NeoForge's `PlayerEvent.StopTracking`, posted at the end of `Se */
    public static final Class<PlayerStopTracking> PLAYERSTOPTRACKING = PlayerStopTracking.class;
    /** Heard before a non-spectator player's swap-hands action. The two mutable stacks start as the off-han */
    public static final Class<PlayerSwapHands> PLAYERSWAPHANDS = PlayerSwapHands.class;
    /** A server player swapped their main and off hands, after both inventory slots changed. Server-side. */
    public static final Class<PlayerSwapWithEquipmentSlot> PLAYERSWAPWITHEQUIPMENTSLOT = PlayerSwapWithEquipmentSlot.class;
    /** `PlayerSwitchHotbarSlotEvent.Post`: a server player switched from hotbar slot `old_slot` to `new_slo */
    public static final Class<PlayerSwitchHotbarSlotPost> PLAYERSWITCHHOTBARSLOTPOST = PlayerSwitchHotbarSlotPost.class;
    /** `PlayerSwitchHotbarSlotEvent.Pre`: a server player is switching from hotbar slot `old_slot` to `new_ */
    public static final Class<PlayerSwitchHotbarSlotPre> PLAYERSWITCHHOTBARSLOTPRE = PlayerSwitchHotbarSlotPre.class;
    /** ServerPlayer.getTabListDisplayName: the name the Tab list shows for `player`, None to let the client */
    public static final Class<PlayerTabListNameFormat> PLAYERTABLISTNAMEFORMAT = PlayerTabListNameFormat.class;
    /** A server player took the book from a lectern, after the menu and block entity changed. `book` is the */
    public static final Class<PlayerTakeLecternBook> PLAYERTAKELECTERNBOOK = PlayerTakeLecternBook.class;
    /** A server player is about to travel through an End gateway at `gateway`. Set `cancel` to leave them a */
    public static final Class<PlayerTeleportEndGateway> PLAYERTELEPORTENDGATEWAY = PlayerTeleportEndGateway.class;
    /** A server player a command teleported (NeoForge's `EntityTeleportEvent`, for a player): `/tp` and `/t */
    public static final Class<PlayerTeleported> PLAYERTELEPORTED = PlayerTeleported.class;
    /** A server player toggled an ageable mob's age lock with a golden dandelion, after the lock and item u */
    public static final Class<PlayerToggleEntityAgeLock> PLAYERTOGGLEENTITYAGELOCK = PlayerToggleEntityAgeLock.class;
    /** A player's client started (`flying`) or stopped flying (vanilla's `handlePlayerAbilities`, which hon */
    public static final Class<PlayerToggleFlight> PLAYERTOGGLEFLIGHT = PlayerToggleFlight.class;
    /** A guest's client changed sneaking in its player input packet, after the hub applied the new state. T */
    public static final Class<PlayerToggleSneak> PLAYERTOGGLESNEAK = PlayerToggleSneak.class;
    /** Relative turn delta about to be applied to the local player (`Entity.turn`), in `Entity.turn` units  */
    public static final Class<PlayerTurn> PLAYERTURN = PlayerTurn.class;
    /** A server player removed an entity's leash, after it was cleared. */
    public static final Class<PlayerUnleashEntity> PLAYERUNLEASHENTITY = PlayerUnleashEntity.class;
    /** A server applied `velocity` to a player, when syncing changed motion to that player's client. */
    public static final Class<PlayerVelocity> PLAYERVELOCITY = PlayerVelocity.class;
    /** A server player's experience points are about to change through `Player.giveExperiencePoints` (NeoFo */
    public static final Class<PlayerXpChange> PLAYERXPCHANGE = PlayerXpChange.class;
    /** A server player's level is about to change through `Player.giveExperienceLevels`: once per level gai */
    public static final Class<PlayerXpLevelChange> PLAYERXPLEVELCHANGE = PlayerXpLevelChange.class;
    /** A Nether portal was built for a dimension travel, or an End platform was made for an arrival. `pos`  */
    public static final Class<PortalCreate> PORTALCREATE = PortalCreate.class;
    /** A fire placed at `pos` (`state`) found an empty obsidian frame, `shape`, and is about to fill it wit */
    public static final Class<PortalSpawn> PORTALSPAWN = PortalSpawn.class;
    /** NeoForge's `PotionBrewEvent.Post` in `BrewingStandBlockEntity.doBrew`. `stacks` contains the renewed */
    public static final Class<PotionBrewPost> POTIONBREWPOST = PotionBrewPost.class;
    /** A brewing stand at `pos` is about to brew (`PotionBrewEvent.Pre`, in `BrewingStandBlockEntity.doBrew */
    public static final Class<PotionBrewPre> POTIONBREWPRE = PotionBrewPre.class;
    /** A thrown splash or lingering potion applied its hit effects. */
    public static final Class<PotionSplash> POTIONSPLASH = PotionSplash.class;
    /** On the authoritative server, the block at `pos` is being replaced. `state` is its outgoing state. Re */
    public static final Class<PreRemoveSideEffects> PREREMOVESIDEEFFECTS = PreRemoveSideEffects.class;
    /** A hopper at `pos` began an item transfer attempt. This runs after its cooldown and enabled checks, b */
    public static final Class<PrepareHopperTransfer> PREPAREHOPPERTRANSFER = PrepareHopperTransfer.class;
    /** A crafting-grid result was prepared for a server player; `pos` is the crafting table, or None for th */
    public static final Class<PrepareItemCraft> PREPAREITEMCRAFT = PrepareItemCraft.class;
    /** Enchanting offers were calculated for a server player at `pos`. Change `costs` before they are sent  */
    public static final Class<PrepareItemEnchant> PREPAREITEMENCHANT = PrepareItemEnchant.class;
    /**  */
    public static final Class<PrepareRenderBuffersContext> PREPARERENDERBUFFERSCONTEXT = PrepareRenderBuffersContext.class;
    /** Prepare geometry and update retained instance data before pass-bearing world stages execute (NeoForg */
    public static final Class<PrepareRenderBuffers> PREPARERENDERBUFFERS = PrepareRenderBuffers.class;
    /** A smithing result was prepared for a server player at `pos`. Change it before it is sent. */
    public static final Class<PrepareSmithing> PREPARESMITHING = PrepareSmithing.class;
    /** A raid wave has been spawned at `pos`; `wave` is its one-based wave number and `raiders` counts the  */
    public static final Class<RaidSpawnWave> RAIDSPAWNWAVE = RaidSpawnWave.class;
    /** A server raid at `pos` changed to `state` (`triggered`, `victory`, `loss` or `stopped`). `raid` iden */
    public static final Class<RaidStateChange> RAIDSTATECHANGE = RaidStateChange.class;
    /** Whether the rail `state` at `pos` may climb toward a raised rail beside it (`IBaseRailBlockExtension */
    public static final Class<RailCanMakeSlopes> RAILCANMAKESLOPES = RailCanMakeSlopes.class;
    /** The track the rail `state` at `pos` lays for `cart` (`IBaseRailBlockExtension.getRailDirection`), so */
    public static final Class<RailDirection> RAILDIRECTION = RailDirection.class;
    /** Whether the rail `state` at `pos` may make corners (`IBaseRailBlockExtension.isFlexibleRail`). `flex */
    public static final Class<RailFlexible> RAILFLEXIBLE = RailFlexible.class;
    /** Whether the rail `state` may take `shape` (`IBaseRailBlockExtension.isValidRailShape`), asked as it  */
    public static final Class<RailValidShape> RAILVALIDSHAPE = RailValidShape.class;
    /** An authoritative server's `ServerLevel.tickChunk` is about to random-tick the block `state` at `pos` */
    public static final Class<RandomTick> RANDOMTICK = RandomTick.class;
    /** Supply categories and vanilla-shaped displays for custom recipe types. Asked lazily once per recipe  */
    public static final Class<RecipeBookCategories> RECIPEBOOKCATEGORIES = RecipeBookCategories.class;
    /** The server answered a recipe click in a mod menu's recipe book with missing items, and the client is */
    public static final Class<RecipeBookGhost> RECIPEBOOKGHOST = RecipeBookGhost.class;
    /** A player clicked a recipe in the recipe book of a mod menu whose `RecipeBookLayout` is `Mod`, on the */
    public static final Class<RecipeBookPlace> RECIPEBOOKPLACE = RecipeBookPlace.class;
    /** Items a mod's own recipe type takes in a station slot, added to the recipe property sets (`RecipeMan */
    public static final Class<RecipePropertySets> RECIPEPROPERTYSETS = RecipePropertySets.class;
    /** Additional ingredient containers for server player `player` placing or checking a recipe in the mod  */
    public static final Class<RecipeSources> RECIPESOURCES = RecipeSources.class;
    /** The server's recipes of `recipe_types` arrived (NeoForge's `RecipesReceivedEvent`): `host.recipes_of */
    public static final Class<RecipesReceived> RECIPESRECEIVED = RecipesReceived.class;
    /**  */
    public static final Class<RefreshCommands> REFRESHCOMMANDS = RefreshCommands.class;
    /** The mob's mod brain behaviors, joined into the species' brain beside vanilla's (#824): built whereve */
    public static final Class<RegisterBehaviors> REGISTERBEHAVIORS = RegisterBehaviors.class;
    /** Register the block-state definition types a mod adds (NeoForge's `RegisterBlockStateModels`, its `re */
    public static final Class<RegisterBlockStateModels> REGISTERBLOCKSTATEMODELS = RegisterBlockStateModels.class;
    /** The tint sources of blocks (NeoForge's `RegisterColorHandlersEvent.BlockTintSources`, vanilla's `Blo */
    public static final Class<Color> COLOR = Color.class;
    /**  */
    public static final Class<RegisterBlockTintSources> REGISTERBLOCKTINTSOURCES = RegisterBlockTintSources.class;
    /** Say which fluid, and how much, one of your cauldron blocks holds (NeoForge `RegisterCauldronFluidCon */
    public static final Class<RegisterCauldronFluidContent> REGISTERCAULDRONFLUIDCONTENT = RegisterCauldronFluidContent.class;
    /** Register cauldron item interactions, by exact item or by item tag, on both sides before snapshot pub */
    public static final Class<RegisterCauldronInteraction> REGISTERCAULDRONINTERACTION = RegisterCauldronInteraction.class;
    /** The client's own commands (NeoForge's `RegisterClientCommandsEvent`): push each usage with its execu */
    public static final Class<RegisterClientCommands> REGISTERCLIENTCOMMANDS = RegisterClientCommands.class;
    /** Register worn equipment providers on the client, like NeoForge's RegisterClientExtensionsEvent. Each */
    public static final Class<RegisterClientItemExtensions> REGISTERCLIENTITEMEXTENSIONS = RegisterClientItemExtensions.class;
    /** Register client tooltip component factories for custom `TooltipComponentData` types (NeoForge's `Reg */
    public static final Class<RegisterClientTooltipComponentFactories> REGISTERCLIENTTOOLTIPCOMPONENTFACTORIES = RegisterClientTooltipComponentFactories.class;
    /**  */
    public static final Class<RegisterColorResolvers> REGISTERCOLORRESOLVERS = RegisterColorResolvers.class;
    /** The commands native mods add to the server's command tree: push each usage with its executor attache */
    public static final Class<RegisterCommands> REGISTERCOMMANDS = RegisterCommands.class;
    /** Append tasks for this connecting profile, on the server thread after the built-in configuration step */
    public static final Class<RegisterConfigurationTasks> REGISTERCONFIGURATIONTASKS = RegisterConfigurationTasks.class;
    /** Register F3 debug entries once at client startup (NeoForge's `RegisterDebugEntriesEvent`). Each mod  */
    public static final Class<RegisterDebugEntries> REGISTERDEBUGENTRIES = RegisterDebugEntries.class;
    /** Collect world-space debug renderers at each client renderer-list refresh (NeoForge's `RegisterDebugR */
    public static final Class<RegisterDebugRenderers> REGISTERDEBUGRENDERERS = RegisterDebugRenderers.class;
    /** Register loading-screen factories once at client startup (NeoForge's `RegisterDimensionTransitionScr */
    public static final Class<RegisterDimensionTransitionScreen> REGISTERDIMENSIONTRANSITIONSCREEN = RegisterDimensionTransitionScreen.class;
    /** Register codecs in the enchantment value and entity effect type registries. Selected definitions bin */
    public static final Class<RegisterEnchantmentEffects> REGISTERENCHANTMENTEFFECTS = RegisterEnchantmentEffects.class;
    /** The layers a mod inspects, hides or adds on living entity renderers (NeoForge's `EntityRenderersEven */
    public static final Class<Submit> SUBMIT = Submit.class;
    /**  */
    public static final Class<RegisterEntityLayers> REGISTERENTITYLAYERS = RegisterEntityLayers.class;
    /**  */
    public static final Class<RegisterEntityRenderers> REGISTERENTITYRENDERERS = RegisterEntityRenderers.class;
    /** Register the screen effect spectating an entity type puts on, once at client startup (NeoForge's `Re */
    public static final Class<RegisterEntitySpectatorShaders> REGISTERENTITYSPECTATORSHADERS = RegisterEntitySpectatorShaders.class;
    /** The models of your world fluids (NeoForge's `RegisterFluidModelsEvent`): call `event.register(model) */
    public static final Class<RegisterFluidModels> REGISTERFLUIDMODELS = RegisterFluidModels.class;
    /** Register namespaced test functions before the world's test definitions load. Each function runs with */
    public static final Class<RegisterGameTests> REGISTERGAMETESTS = RegisterGameTests.class;
    /** The mob's mod goals, added to its two selectors as `GoalSelector.addGoal` does in vanilla's `registe */
    public static final Class<RegisterGoals> REGISTERGOALS = RegisterGoals.class;
    /** Register, wrap or replace a HUD layer with an owned draw callback (NeoForge's `RegisterGuiLayersEven */
    public static final Class<RegisterGuiLayers> REGISTERGUILAYERS = RegisterGuiLayers.class;
    /** Register the item model node types a mod adds (NeoForge's `RegisterItemModelsEvent`). Asked once at  */
    public static final Class<RegisterItemModels> REGISTERITEMMODELS = RegisterItemModels.class;
    /** Register the item tint sources a mod adds (NeoForge's `RegisterColorHandlersEvent.ItemTintSources`). */
    public static final Class<RegisterItemTintSources> REGISTERITEMTINTSOURCES = RegisterItemTintSources.class;
    /** Register the custom animation targets and interpolations a mod adds for keyframe animation files to  */
    public static final Class<RegisterJsonAnimationTypes> REGISTERJSONANIMATIONTYPES = RegisterJsonAnimationTypes.class;
    /** Register suppliers for entity model layers (NeoForge's `EntityRenderersEvent.RegisterLayerDefinition */
    public static final Class<RegisterLayerDefinitions> REGISTERLAYERDEFINITIONS = RegisterLayerDefinitions.class;
    /** Register the model loaders a mod adds (NeoForge's `ModelEvent.RegisterLoaders`). Asked once at start */
    public static final Class<RegisterModelLoaders> REGISTERMODELLOADERS = RegisterModelLoaders.class;
    /** Register the render groups a mod's particles draw in (NeoForge's `RegisterParticleGroupsEvent`). Cal */
    public static final Class<RegisterParticleGroups> REGISTERPARTICLEGROUPS = RegisterParticleGroups.class;
    /** Registers logical-client sprite-set factories for already registered [`ParticleType`]s (NeoForge's ` */
    public static final Class<RegisterParticleProviders> REGISTERPARTICLEPROVIDERS = RegisterParticleProviders.class;
    /** Register pipeline modifiers once at client startup (NeoForge's `RegisterPipelineModifiersEvent`): ca */
    public static final Class<RegisterPipelineModifiers> REGISTERPIPELINEMODIFIERS = RegisterPipelineModifiers.class;
    /** Register client editor factories for world-preset keys once at startup (NeoForge's `RegisterPresetEd */
    public static final Class<Title> TITLE = Title.class;
    /**  */
    public static final Class<RegisterPresetEditors> REGISTERPRESETEDITORS = RegisterPresetEditors.class;
    /** Register the numeric `minecraft:range_dispatch` item model properties a mod adds (NeoForge's `Regist */
    public static final Class<RegisterRangeSelectItemModelProperty> REGISTERRANGESELECTITEMMODELPROPERTY = RegisterRangeSelectItemModelProperty.class;
    /** Claim at client registration that this enabled mod provides render controls, by pushing `()` onto `e */
    public static final Class<RegisterRenderControls> REGISTERRENDERCONTROLS = RegisterRenderControls.class;
    /** Register render pipelines and custom render types once at client startup (NeoForge's `RegisterRender */
    public static final Class<RegisterRenderPipelines> REGISTERRENDERPIPELINES = RegisterRenderPipelines.class;
    /** Register modifiers that attach typed data to [`EntityRenderState`] right after vanilla extraction, b */
    public static final Class<RegisterRenderStateModifiers> REGISTERRENDERSTATEMODIFIERS = RegisterRenderStateModifiers.class;
    /** Register the categorical `minecraft:select` item model properties a mod adds (NeoForge's `RegisterSe */
    public static final Class<RegisterSelectItemModelProperty> REGISTERSELECTITEMMODELPROPERTY = RegisterSelectItemModelProperty.class;
    /** Register factories for special item model types (NeoForge's `RegisterSpecialModelRendererEvent`). Ca */
    public static final Class<RegisterSpecialModelRenderer> REGISTERSPECIALMODELRENDERER = RegisterSpecialModelRenderer.class;
    /** Register the atlas sprite source types a mod adds (NeoForge's `RegisterSpriteSourcesEvent`). Asked o */
    public static final Class<RegisterSpriteSources> REGISTERSPRITESOURCES = RegisterSpriteSources.class;
    /** Declare atlases beside the game's (`RegisterTextureAtlasesEvent`). Call `event.register(atlas)` with */
    public static final Class<RegisterTextureAtlases> REGISTERTEXTUREATLASES = RegisterTextureAtlases.class;
    /** Declare villager professions once per mod load, before world admission. The engine resolves every re */
    public static final Class<RegisterVillagerProfessions> REGISTERVILLAGERPROFESSIONS = RegisterVillagerProfessions.class;
    /** `Item.releaseUsing` of `stack`: `entity` let it go with `time_left` ticks of its `use_duration` left */
    public static final Class<ReleaseUsing> RELEASEUSING = ReleaseUsing.class;
    /** Choose the state left by removing your block. Return a state in `answer` to replace vanilla's fluid  */
    public static final Class<RemoveBlock> REMOVEBLOCK = RemoveBlock.class;
    /** Before this window's player's first-person `left` or right arm is drawn (`RenderArmEvent`, in `rende */
    public static final Class<RenderArm> RENDERARM = RenderArm.class;
    /** Final world fog, after the computed color hook, ordinary calculations and Sunrise's fog option, befo */
    public static final Class<RenderFog> RENDERFOG = RenderFog.class;
    /** Once a frame, in a world or not, right after the frame was rendered (NeoForge's `RenderFrameEvent.Po */
    public static final Class<RenderFramePost> RENDERFRAMEPOST = RenderFramePost.class;
    /** Once a frame, in a world or not, after Sunrise's extras and just before the frame is rendered (NeoFo */
    public static final Class<RenderFramePre> RENDERFRAMEPRE = RenderFramePre.class;
    /** After the complete in-world HUD layer walk (NeoForge's `RenderGuiEvent.Post`), including under F1, a */
    public static final Class<RenderGuiPost> RENDERGUIPOST = RenderGuiPost.class;
    /** Before the in-world HUD layer walk (NeoForge's `RenderGuiEvent.Pre`), including under F1. Return `Fl */
    public static final Class<RenderGuiPre> RENDERGUIPRE = RenderGuiPre.class;
    /** Before one first-person hand of this window's player is drawn (`RenderHandEvent`, client): a hand th */
    public static final Class<RenderHand> RENDERHAND = RenderHand.class;
    /** Before a visible item frame's item or map is drawn. Cancel hides the item, not the frame. */
    public static final Class<RenderItemInFrame> RENDERITEMINFRAME = RenderItemInFrame.class;
    /**  */
    public static final Class<RenderLevelStageContext> RENDERLEVELSTAGECONTEXT = RenderLevelStageContext.class;
    /** Observe or draw world geometry at an active stage of a world view (NeoForge 26.3's `RenderLevelStage */
    public static final Class<RenderLevelStage> RENDERLEVELSTAGE = RenderLevelStage.class;
    /** After a living entity is drawn (NeoForge's `RenderLivingEvent.Post`): once a frame for each mob and  */
    public static final Class<RenderLivingPost> RENDERLIVINGPOST = RenderLivingPost.class;
    /** Before a living entity is drawn (NeoForge's `RenderLivingEvent.Pre`): once a frame for each mob and  */
    public static final Class<RenderLivingPre> RENDERLIVINGPRE = RenderLivingPre.class;
    /** Name tag visibility and optional replacement text. */
    public static final Class<RenderNameTagCanRender> RENDERNAMETAGCANRENDER = RenderNameTagCanRender.class;
    /** Before one line of an entity's name tag is drawn (NeoForge's `RenderNameTagEvent.DoRender`): once a  */
    public static final Class<RenderNameTagDoRender> RENDERNAMETAGDORENDER = RenderNameTagDoRender.class;
    /** Asked as a frame is built and drawn: set what your mod needs in `RenderNeeds`, including entity runs */
    public static final Class<RenderNeeds> RENDERNEEDS = RenderNeeds.class;
    /** After a player is drawn (NeoForge's `RenderPlayerEvent.Post`): once a frame for each player whose `r */
    public static final Class<RenderPlayerPost> RENDERPLAYERPOST = RenderPlayerPost.class;
    /** Before a player is drawn (NeoForge's `RenderPlayerEvent.Pre`): once a frame for each other player in */
    public static final Class<RenderPlayerPre> RENDERPLAYERPRE = RenderPlayerPre.class;
    /** `RenderTooltipEvent.GatherComponents`: the elements of `stack`'s tooltip (`ItemStack.getTooltipLines */
    public static final Class<RenderTooltipGatherComponents> RENDERTOOLTIPGATHERCOMPONENTS = RenderTooltipGatherComponents.class;
    /** `RenderTooltipEvent.Pre`: a tooltip whose components have been prepared and are about to be measured */
    public static final Class<RenderTooltipPre> RENDERTOOLTIPPRE = RenderTooltipPre.class;
    /** `RenderTooltipEvent.Texture`: the look of a tooltip box about to be drawn. Set `texture` to a toolti */
    public static final Class<RenderTooltipTexture> RENDERTOOLTIPTEXTURE = RenderTooltipTexture.class;
    /** Presentation-only view transform applied at vanilla's `GameRenderer.bobHurt` / `bobView` stage, afte */
    public static final Class<RenderViewTransform> RENDERVIEWTRANSFORM = RenderViewTransform.class;
    /** Select the local player's skin texture and model together, at vanilla's `AbstractClientPlayer.getSki */
    public static final Class<ResolvePlayerSkin> RESOLVEPLAYERSKIN = ResolvePlayerSkin.class;
    /** A server player's client answered a resource pack in play (vanilla's `ServerboundResourcePackPacket` */
    public static final Class<ResourcePackStatus> RESOURCEPACKSTATUS = ResourcePackStatus.class;
    /** Where a player whose respawn point is the block `state` at `pos` stands up when they respawn there ( */
    public static final Class<RespawnPosition> RESPAWNPOSITION = RespawnPosition.class;
    /** Where a mod's vehicle puts one of its passengers: vanilla's `Entity.positionRider(Entity, MoveFuncti */
    public static final Class<RiderPosition> RIDERPOSITION = RiderPosition.class;
    /** A player right clicks a block (NeoForge's `PlayerInteractEvent.RightClickBlock`): once per hand, whe */
    public static final Class<RightClickBlock> RIGHTCLICKBLOCK = RightClickBlock.class;
    /** The local player right-clicks empty space with an empty `hand`. Client-side only; the server does no */
    public static final Class<RightClickEmpty> RIGHTCLICKEMPTY = RightClickEmpty.class;
    /** `PlayerInteractEvent.RightClickItem`, immediately before `Item.use`. Cancel skips its Part and vanil */
    public static final Class<RightClickItem> RIGHTCLICKITEM = RightClickItem.class;
    /** A structure template is about to place the block `state` at `pos` turned by `rotation` (`IBlockExten */
    public static final Class<Rotate> ROTATE = Rotate.class;
    /** A character was typed at the open screen (`ScreenEvent.CharacterTyped.Pre`, vanilla's `Screen.charTy */
    public static final Class<ScreenCharTypedPre> SCREENCHARTYPEDPRE = ScreenCharTypedPre.class;
    /** The foreground `screen` is being replaced (`ScreenEvent.Closing`), after `screen_opening` let it. Th */
    public static final Class<ScreenClosing> SCREENCLOSING = ScreenClosing.class;
    /** The hook `native_screen_exclusion` asks: a mod adds the rectangles it draws over `screen` (a side pa */
    public static final Class<ScreenExclusionAreas> SCREENEXCLUSIONAREAS = ScreenExclusionAreas.class;
    /** Files were dropped on the window while a screen is open (vanilla's `Screen.onFilesDrop`, called by ` */
    public static final Class<ScreenFilesDropped> SCREENFILESDROPPED = ScreenFilesDropped.class;
    /** A screen initialized or rebuilt its children (`ScreenEvent.Init.Post`, vanilla's `Screen.init` / `Sc */
    public static final Class<ScreenInitPost> SCREENINITPOST = ScreenInitPost.class;
    /** Before a screen builds its default widgets (`ScreenEvent.Init.Pre`, vanilla's `Screen.init` / `Scree */
    public static final Class<ScreenInitPre> SCREENINITPRE = ScreenInitPre.class;
    /** A mouse press after the receiving screen handled or declined it (`ScreenEvent.MouseButtonPressed.Pos */
    public static final Class<ScreenMouseButtonPressedPost> SCREENMOUSEBUTTONPRESSEDPOST = ScreenMouseButtonPressedPost.class;
    /** A mouse release after the receiving screen handled or declined it (`ScreenEvent.MouseButtonReleased. */
    public static final Class<ScreenMouseButtonReleasedPost> SCREENMOUSEBUTTONRELEASEDPOST = ScreenMouseButtonReleasedPost.class;
    /** A held-button pointer movement that the receiving screen (and its mounted widgets) did not handle (` */
    public static final Class<ScreenMouseDraggedPost> SCREENMOUSEDRAGGEDPOST = ScreenMouseDraggedPost.class;
    /** A mouse wheel scroll that the receiving screen (and its mounted widgets) did not handle (`ScreenEven */
    public static final Class<ScreenMouseScrolledPost> SCREENMOUSESCROLLEDPOST = ScreenMouseScrolledPost.class;
    /** A key press that neither the receiving screen nor its mounted widgets took (`ScreenEvent.KeyPressed. */
    public static final Class<ScreenKeyPressedPost> SCREENKEYPRESSEDPOST = ScreenKeyPressedPost.class;
    /** A key release that neither the receiving screen nor its mounted widgets took (`ScreenEvent.KeyReleas */
    public static final Class<ScreenKeyReleasedPost> SCREENKEYRELEASEDPOST = ScreenKeyReleasedPost.class;
    /** A typed character that neither the receiving screen nor its mounted widgets took (`ScreenEvent.Chara */
    public static final Class<ScreenCharTypedPost> SCREENCHARTYPEDPOST = ScreenCharTypedPost.class;
    /** A key went down over the open screen (`ScreenEvent.KeyPressed.Pre`, vanilla's `Screen.keyPressed`):  */
    public static final Class<ScreenKeyPressedPre> SCREENKEYPRESSEDPRE = ScreenKeyPressedPre.class;
    /** Before the currently open screen handles a named key's release. Window releases, control-socket `key */
    public static final Class<ScreenKeyReleasedPre> SCREENKEYRELEASEDPRE = ScreenKeyReleasedPre.class;
    /** A press about to go to `Screen.mouseClicked` (`ScreenEvent.MouseButtonPressed.Pre`). `screen` is the */
    public static final Class<ScreenMouseButtonPressedPre> SCREENMOUSEBUTTONPRESSEDPRE = ScreenMouseButtonPressedPre.class;
    /** A mouse button went up over the open screen (`ScreenEvent.MouseButtonReleased.Pre`, vanilla's `Scree */
    public static final Class<ScreenMouseButtonReleasedPre> SCREENMOUSEBUTTONRELEASEDPRE = ScreenMouseButtonReleasedPre.class;
    /** Before a real held-button movement reaches screen drag handlers. `screen.mouse` is the current GUI p */
    public static final Class<ScreenMouseDraggedPre> SCREENMOUSEDRAGGEDPRE = ScreenMouseDraggedPre.class;
    /** The pointer moved over the open screen (vanilla's `Screen.mouseMoved`, called by `MouseHandler.handl */
    public static final Class<ScreenMouseMovedPre> SCREENMOUSEMOVEDPRE = ScreenMouseMovedPre.class;
    /** The wheel turned over the open screen (`ScreenEvent.MouseScrolled.Pre`, vanilla's `Screen.mouseScrol */
    public static final Class<ScreenMouseScrolledPre> SCREENMOUSESCROLLEDPRE = ScreenMouseScrolledPre.class;
    /** `Gui.setScreen` is about to replace the `current` screen with `new` (`ScreenEvent.Opening`; the scre */
    public static final Class<ScreenOpening> SCREENOPENING = ScreenOpening.class;
    /** Raw pointer motion while a mod screen holds the pointer grab (`ScreensClientHost::set_pointer_grab`) */
    public static final Class<ScreenPointerMotion> SCREENPOINTERMOTION = ScreenPointerMotion.class;
    /** Before a screen's preedit handler (`ScreenEvent.Preedit.Pre`, vanilla's `GuiEventListener.preeditUpd */
    public static final Class<ScreenPreeditPre> SCREENPREEDITPRE = ScreenPreeditPre.class;
    /** After a screen's preedit handler (`ScreenEvent.Preedit.Post`) and only when no text field took the c */
    public static final Class<ScreenPreeditPost> SCREENPREEDITPOST = ScreenPreeditPost.class;
    /** Ahead of the effect panels beside the survival and creative inventories (`ScreenEvent.RenderInventor */
    public static final Class<ScreenRenderInventoryMobEffects> SCREENRENDERINVENTORYMOBEFFECTS = ScreenRenderInventoryMobEffects.class;
    /** The open screen has drawn itself and its tooltips (`Screen.render`, the point of `ScreenEvent.Render */
    public static final Class<ScreenRenderPost> SCREENRENDERPOST = ScreenRenderPost.class;
    /** Before the open screen draws itself (`ScreenEvent.Render.Pre`, vanilla's `Screen.renderWithTooltips` */
    public static final Class<ScreenRenderPre> SCREENRENDERPRE = ScreenRenderPre.class;
    /** The open screen is about to draw its contents (`ScreenEvent.Render.Background`, after vanilla's `ren */
    public static final Class<ScreenRenderBackground> SCREENRENDERBACKGROUND = ScreenRenderBackground.class;
    /** The open screen has drawn its contents (`ScreenEvent.Render.Foreground`, vanilla's point before the  */
    public static final Class<ScreenRenderForeground> SCREENRENDERFOREGROUND = ScreenRenderForeground.class;
    /** Room for a mod's own panels beside the open container screen's window, in GUI pixels: `left` and `ri */
    public static final Class<ScreenRoom> SCREENROOM = ScreenRoom.class;
    /** `Screen.renderTransparentBackground`: draws the translucent dark background behind an in-game screen */
    public static final Class<ScreenTransparentBackground> SCREENTRANSPARENTBACKGROUND = ScreenTransparentBackground.class;
    /** An F2 screenshot has been read back, before either PNG is written (`ScreenshotEvent`). Runs on the c */
    public static final Class<Screenshot> SCREENSHOT = Screenshot.class;
    /** A sculk catalyst at `pos` has begun blooming after taking experience. The catalyst block state has c */
    public static final Class<SculkBloom> SCULKBLOOM = SculkBloom.class;
    /** A chunk section in the player's current level is about to mesh: return one `SectionVisibility` or `N */
    public static final Class<SectionVisibility> SECTIONVISIBILITY = SectionVisibility.class;
    /** The server is about to open its worlds: nothing of the world is loaded yet (NeoForge's `ServerAboutT */
    public static final Class<ServerAboutToStart> SERVERABOUTTOSTART = ServerAboutToStart.class;
    /** NeoForge's `ServerChatEvent`: a player's chat message, through their chain, is about to be broadcast */
    public static final Class<ServerChat> SERVERCHAT = ServerChat.class;
    /** A level event is about to go out from the server (`ServerLevel.levelEvent` and `globalLevelEvent`):  */
    public static final Class<ServerLevelEvent> SERVERLEVELEVENT = ServerLevelEvent.class;
    /** The server has opened its worlds and is about to run its tick loop (NeoForge's `ServerStartedEvent`) */
    public static final Class<ServerStarted> SERVERSTARTED = ServerStarted.class;
    /** Fired once on both dedicated and integrated servers after configured world and level loading (`level */
    public static final Class<ServerStarting> SERVERSTARTING = ServerStarting.class;
    /** Fired once at the end of server teardown (NeoForge's `ServerStoppedEvent` via `ServerLifecycleHooks. */
    public static final Class<ServerStopped> SERVERSTOPPED = ServerStopped.class;
    /** Fired once at the start of an orderly server shutdown (NeoForge's `ServerStoppingEvent` in `Minecraf */
    public static final Class<ServerStopping> SERVERSTOPPING = ServerStopping.class;
    /** The authoritative server tick's phases: `ServerTickStart` before any level is ticked (NeoForge's `Se */
    public static final Class<ServerTick> SERVERTICK = ServerTick.class;
    /** `MinecraftServer.onTickRateChanged`, before the server adjusts its autosave wait. Runs after every s */
    public static final Class<ServerTickRateChanged> SERVERTICKRATECHANGED = ServerTickRateChanged.class;
    /** Runs on the server once for the placed block, after vanilla's `Block.setPlacedBy` work and before `I */
    public static final Class<SetPlacedBy> SETPLACEDBY = SetPlacedBy.class;
    /** A registered setting changed through a typed write, Options > Mods, or a settings reload. Runs on th */
    public static final Class<SettingChanged> SETTINGCHANGED = SettingChanged.class;
    /** The values native mods hand their shader packs in this frame, `partial` ticks past the last tick (0  */
    public static final Class<ShaderParams> SHADERPARAMS = ShaderParams.class;
    /** `MobEffect.shouldApplyEffectTickThisTick` for this Part's effect. Each Part starts with `apply = fal */
    public static final Class<ShouldApplyEffectTickThisTick> SHOULDAPPLYEFFECTTICKTHISTICK = ShouldApplyEffectTickThisTick.class;
    /** NeoForge's `IItemExtension.shouldCauseBlockBreakReset`: does a break restart because the main hand c */
    public static final Class<ShouldCauseBlockBreakReset> SHOULDCAUSEBLOCKBREAKRESET = ShouldCauseBlockBreakReset.class;
    /** NeoForge's `IItemExtension.shouldCauseReequipAnimation`: does the first-person hand lower and raise  */
    public static final Class<ShouldCauseReequipAnimation> SHOULDCAUSEREEQUIPANIMATION = ShouldCauseReequipAnimation.class;
    /** `IBlockExtension.shouldCheckWeakPower`: set `check` to decide whether indirect power is read through */
    public static final Class<ShouldCheckWeakPower> SHOULDCHECKWEAKPOWER = ShouldCheckWeakPower.class;
    /** Whether a fluid's side beside a block state uses the fluid's overlay sprite (water's `water_overlay` */
    public static final Class<ShouldDisplayFluidOverlay> SHOULDDISPLAYFLUIDOVERLAY = ShouldDisplayFluidOverlay.class;
    /** Whether a block state hides the face a fluid beside it draws toward it (`IBlockExtension.shouldHideA */
    public static final Class<ShouldHideAdjacentFluidFace> SHOULDHIDEADJACENTFLUIDFACE = ShouldHideAdjacentFluidFace.class;
    /** `BlockBehaviour.shouldRedstoneWireConnectTo`: set `connected` to say whether redstone wire connects  */
    public static final Class<ShouldRedstoneWireConnectTo> SHOULDREDSTONEWIRECONNECTTO = ShouldRedstoneWireConnectTo.class;
    /** Enough players have slept through the night in level `dimension` and the clock is about to move to t */
    public static final Class<SleepFinishedTime> SLEEPFINISHEDTIME = SleepFinishedTime.class;
    /** Enough players sleep in level `dimension` to skip the night (vanilla's `ServerLevel.tick`, once `Sle */
    public static final Class<SleepSkipNight> SLEEPSKIPNIGHT = SleepSkipNight.class;
    /** The players or the sleepers of level `dimension` changed, and the game is about to show everyone the */
    public static final Class<SleepStatusAnnounce> SLEEPSTATUSANNOUNCE = SleepStatusAnnounce.class;
    /** How many players must sleep in level `dimension` to skip the night: vanilla's `SleepStatus.sleepersN */
    public static final Class<SleepersNeeded> SLEEPERSNEEDED = SleepersNeeded.class;
    /** `CampfireBlock.isSmokeSource` on both sides for the block `state` under a campfire, as the campfire  */
    public static final Class<SmokeSource> SMOKESOURCE = SmokeSource.class;
    /** `starting` is true for starts and loop replays, false for a live channel refresh. A ticking sound's  */
    public static final Class<PlaySound> PLAYSOUND = PlaySound.class;
    /** A sound that is not streamed has started on `channel` (`PlaySoundSourceEvent`), after the engine set */
    public static final Class<PlaySoundSource> PLAYSOUNDSOURCE = PlaySoundSource.class;
    /** A streamed sound (music, a record) has started on `channel` (`PlayStreamingSourceEvent`): `sound` is */
    public static final Class<PlayStreamingSource> PLAYSTREAMINGSOURCE = PlayStreamingSource.class;
    /** The sound engine opened its output (`SoundEngineLoadEvent`): once at window start, after each resour */
    public static final Class<SoundEngineLoad> SOUNDENGINELOAD = SoundEngineLoad.class;
    /**  */
    public static final Class<SoundPlay> SOUNDPLAY = SoundPlay.class;
    /** A block state's contextual sound type (`IBlockExtension.getSoundType`) is being read. `pos` and `sta */
    public static final Class<SoundType> SOUNDTYPE = SoundType.class;
    /** The world's spawn point changed to `pos` in level `dimension`, facing `angle`. */
    public static final Class<SpawnChange> SPAWNCHANGE = SpawnChange.class;
    /** NeoForge's `SpawnClusterSizeEvent`: how many mobs one natural spawn group may contain. Runs at the g */
    public static final Class<SpawnClusterSize> SPAWNCLUSTERSIZE = SpawnClusterSize.class;
    /** Whether a monster spawner in `dimension` is active this tick: vanilla's `BaseSpawner.isNearPlayer`,  */
    public static final Class<SpawnerActive> SPAWNERACTIVE = SpawnerActive.class;
    /** A sponge at `pos` absorbed water and became wet. Server-side. */
    public static final Class<SpongeAbsorb> SPONGEABSORB = SpongeAbsorb.class;
    /** A server entity is about to be placed by `/spreadplayers` (NeoForge's `EntityTeleportEvent.SpreadPla */
    public static final Class<SpreadPlayersTeleport> SPREADPLAYERSTELEPORT = SpreadPlayersTeleport.class;
    /** A player finished editing a sign: `ServerGamePacketListenerImpl.updateSignText` has taken their upda */
    public static final Class<SignChanged> SIGNCHANGED = SignChanged.class;
    /** Models no blockstate names, registered once on the client before resources load. Use [`StandaloneMod */
    public static final Class<StandaloneModels> STANDALONEMODELS = StandaloneModels.class;
    /** The block state the camera at `viewpoint` sees of the block `state` at `pos` (`IBlockExtension.getSt */
    public static final Class<StateAtViewpoint> STATEATVIEWPOINT = StateAtViewpoint.class;
    /** Choose a block's placement candidate (`Block.getStateForPlacement(BlockPlaceContext)`), with `state` */
    public static final Class<StateForPlacement> STATEFORPLACEMENT = StateForPlacement.class;
    /** Opt a block with a registered block entity type into state-aware creation. Asked once per block when */
    public static final Class<StatefulBlockEntity> STATEFULBLOCKENTITY = StatefulBlockEntity.class;
    /** `Block.stepOn` in `Entity.applyEffectsFromBlocks`, before inside-block effects. It runs on the block */
    public static final Class<StepOn> STEPON = StepOn.class;
    /**  */
    public static final Class<WorldDrawContext> WORLDDRAWCONTEXT = WorldDrawContext.class;
    /** Submit unlit geometry after particle submission, before opaque rendering (NeoForge 26.3 `SubmitCusto */
    public static final Class<SubmitCustomGeometry> SUBMITCUSTOMGEOMETRY = SubmitCustomGeometry.class;
    /** Propose inline images for one nonempty, translated text run in chat history or on either face of a s */
    public static final Class<SubstituteInlineImages> SUBSTITUTEINLINEIMAGES = SubstituteInlineImages.class;
    /** NeoForge's `IItemExtension.supportsEnchantment`: may this item's stack receive `enchantment` (an id  */
    public static final Class<SupportsEnchantment> SUPPORTSENCHANTMENT = SupportsEnchantment.class;
    /** NeoForge's `SweepAttackEvent`: a player's damaging melee hit on a `target` (`minecraft:zombie`, `min */
    public static final Class<SweepAttack> SWEEPATTACK = SweepAttack.class;
    /** A guest asked to complete `command`; owned API `Suggestion` records may be added to or filtered from */
    public static final Class<TabComplete> TABCOMPLETE = TabComplete.class;
    /** Tags changed, and what depends on them should be rebuilt (NeoForge's `TagsUpdatedEvent`); `cause` sa */
    public static final Class<TagsUpdated> TAGSUPDATED = TagsUpdated.class;
    /** A projectile hit the target block at `pos`, which now has `strength` output power. Server-side. */
    public static final Class<TargetHit> TARGETHIT = TargetHit.class;
    /** A server entity is about to be teleported by `/tp` or `/teleport` (NeoForge's `EntityTeleportEvent.T */
    public static final Class<TeleportCommand> TELEPORTCOMMAND = TeleportCommand.class;
    /** An atlas was stitched and published (`TextureAtlasStitchedEvent`): `atlas` names it. Fires once per  */
    public static final Class<TextureAtlasStitched> TEXTUREATLASSTITCHED = TextureAtlasStitched.class;
    /** An authoritative server's `ServerLevel.tickBlock` is about to run a due scheduled tick of the block  */
    public static final Class<TickBlock> TICKBLOCK = TickBlock.class;
    /** How many milliseconds a client tick lasts (`Minecraft.getTickTargetMillis`, the target the window's  */
    public static final Class<TickTargetMillis> TICKTARGETMILLIS = TickTargetMillis.class;
    /** Each client tick, before the client runs vanilla's per-tick weather effects (`ClientLevel.tickWeathe */
    public static final Class<TickWeatherEffects> TICKWEATHEREFFECTS = TickWeatherEffects.class;
    /** A manual clock write is about to move the clock: `cause` is `command` for `/time` or `mod` for a lev */
    public static final Class<TimeSkip> TIMESKIP = TimeSkip.class;
    /** TNT at `pos` is about to be lit (primed): a flint and steel or a fire charge on it, fire burning it, */
    public static final Class<TntPrimed> TNTPRIMED = TntPrimed.class;
    /** A client toast is about to enter its queue (`ToastAddEvent`). Return `Flow::Cancel` to discard only  */
    public static final Class<ToastAdd> TOASTADD = ToastAdd.class;
    /** The state the block `state` becomes under a tool action (`IBlockExtension.getToolModifiedState`: an  */
    public static final Class<ToolModifiedState> TOOLMODIFIEDSTATE = ToolModifiedState.class;
    /** `Item.appendHoverText`: an item's own lines in its tooltip, after its name and before its components */
    public static final Class<Tooltip> TOOLTIP = Tooltip.class;
    /** Optional tooltip component data for this item stack (`Item.getTooltipImage`). Answer `Some(TooltipCo */
    public static final Class<TooltipImage> TOOLTIPIMAGE = TooltipImage.class;
    /** A server player selected trade `index` from `villager` in the trading menu. */
    public static final Class<TradeSelect> TRADESELECT = TradeSelect.class;
    /** A server player's take from a villager or wandering trader, once per trade, after its statistic and  */
    public static final Class<TradeWithVillager> TRADEWITHVILLAGER = TradeWithVillager.class;
    /** `Item.getUseAnimation` of `stack`: the animation the renderer draws while the stack is in use, which */
    public static final Class<UseAnimation> USEANIMATION = UseAnimation.class;
    /** `Item.getUseDuration` of `stack`, in ticks: `duration` arrives with vanilla's (a consumable's time,  */
    public static final Class<UseDuration> USEDURATION = UseDuration.class;
    /** A player uses `stack` (right click) with `self.hand` on the block at `pos`, `face` the face clicked  */
    public static final Class<UseOn> USEON = UseOn.class;
    /** A player uses `stack` (right click) with `self.hand`: in the air, or on a block once `native_use_on` */
    public static final Class<UseItem> USEITEM = UseItem.class;
    /** `UseItemOnBlockEvent`: after a phase was chosen, before its Part or vanilla behaviour. Cancel skips  */
    public static final Class<UseItemOnBlock> USEITEMONBLOCK = UseItemOnBlock.class;
    /** A vanilla game event is about to reach its listeners (NeoForge's `VanillaGameEvent`, vanilla's `Leve */
    public static final Class<VanillaGameEvent> VANILLAGAMEEVENT = VanillaGameEvent.class;
    /** A vault at `pos` changed to `state`. Its block state is updated. Server-side. */
    public static final Class<VaultChangeState> VAULTCHANGESTATE = VaultChangeState.class;
    /** A vault at `pos` is about to eject a loot item. */
    public static final Class<VaultLoot> VAULTLOOT = VaultLoot.class;
    /** A boat or minecart was created at `pos`, after it joined the level. `kind` is the vehicle type. Serv */
    public static final Class<VehicleCreate> VEHICLECREATE = VehicleCreate.class;
    /** A vehicle is about to take damage from a player's attack. `kind` is `boat` or the minecart type; mod */
    public static final Class<VehicleDamage> VEHICLEDAMAGE = VehicleDamage.class;
    /** A boat or minecart is about to be destroyed at `pos`. TNT minecarts that prime instead of breaking a */
    public static final Class<VehicleDestroy> VEHICLEDESTROY = VehicleDestroy.class;
    /** A boat or minecart (`kind`, `minecraft:oak_boat`) moved since the last tick (`VehicleMoveEvent`): `f */
    public static final Class<VehicleMoved> VEHICLEMOVED = VehicleMoved.class;
    /** A sound of a level the server opened for viewing (#3716) reached this client, and the client asks wh */
    public static final Class<ViewedLevelSound> VIEWEDLEVELSOUND = ViewedLevelSound.class;
    /** The world frame's local, world-space rim and colored-light sources. Push requests; Sunrise validates */
    public static final Class<Visuals> VISUALS = Visuals.class;
    /** Whether this block receives block entity changes through an adjacent conductor. Starts false. */
    public static final Class<WeakChanges> WEAKCHANGES = WeakChanges.class;
    /** Before an explicit server-wide weather parameter write by `/weather`, a mod or a GameTest weather en */
    public static final Class<WeatherChange> WEATHERCHANGE = WeatherChange.class;
    /** The dedicated server's whitelist changed to `enabled`. */
    public static final Class<WhitelistStateUpdate> WHITELISTSTATEUPDATE = WhitelistStateUpdate.class;
    /** Before a wind burst interacts with blocks, `wind_burst(dimension, center, blocks)` receives the shuf */
    public static final Class<WindBurst> WINDBURST = WindBurst.class;
    /** After a window resize or applying a changed GUI scale, fullscreen, or Unicode font setting. `width`  */
    public static final Class<WindowResize> WINDOWRESIZE = WindowResize.class;
    /**  */
    public static final Class<WorldBorder> WORLDBORDER = WorldBorder.class;
    /** When a moving server border reaches its target size at the start of `level`'s normal tick, after the */
    public static final Class<WorldBorderBoundsChangeFinish> WORLDBORDERBOUNDSCHANGEFINISH = WorldBorderBoundsChangeFinish.class;
    /** After the server sets `level`'s border size. `lerp_ticks` is `None` for a fixed size and `Some(reque */
    public static final Class<WorldBorderBoundsChanged> WORLDBORDERBOUNDSCHANGED = WorldBorderBoundsChanged.class;
    /** After the server sets `level`'s border center, including an equal-value direct write. Read the named */
    public static final Class<WorldBorderCenterChanged> WORLDBORDERCENTERCHANGED = WorldBorderCenterChanged.class;
    /** The world is drawn (see [`WorldDrawn`]). Not called on the title screen's panorama. */
    public static final Class<WorldDrawn> WORLDDRAWN = WorldDrawn.class;
    /** The server is starting a world save cycle, before anything is written: before the players, the level */
    public static final Class<WorldSaveStart> WORLDSAVESTART = WorldSaveStart.class;
    /** The server completed a world save cycle. `wait` says chunk writes were flushed before returning. Thi */
    public static final Class<WorldSaved> WORLDSAVED = WorldSaved.class;
    /**  */
    public static final Class<WorldSeed> WORLDSEED = WorldSeed.class;
    /** A world view is drawn (see [`WorldViewDrawn`]): once per view taken this frame, after the frame's wo */
    public static final Class<WorldViewDrawn> WORLDVIEWDRAWN = WorldViewDrawn.class;
    /** Asked once as each frame is built (not on the title screen's panorama): push the world views (see [` */
    public static final Class<WorldViews> WORLDVIEWS = WorldViews.class;
    /** An experience orb looks for a player to follow (NeoForge's `XpOrbTargetingEvent`, `ExperienceOrb.fol */
    public static final Class<XpOrbTargeting> XPORBTARGETING = XpOrbTargeting.class;
    /** `IItemExtension.getXpRepairRatio`: the durability points Mending restores to `stack` per point of ex */
    public static final Class<XpRepairRatio> XPREPAIRRATIO = XpRepairRatio.class;

    /** Registra todos os hooks conhecidos no DustApi. */
    public static void registerAll(DustApi api) {
        api.registerHookClass(AddAttributeTooltips.class);
        api.registerHookClass(AddClientReloadListeners.class);
        api.registerHookClass(AddDestroyEffects.class);
        api.registerHookClass(AddHitEffects.class);
        api.registerHookClass(AddPackFinders.class);
        api.registerHookClass(Add.class);
        api.registerHookClass(AddSectionGeometry.class);
        api.registerHookClass(AddServerReloadListeners.class);
        api.registerHookClass(AdjacentBlockPathType.class);
        api.registerHookClass(AffectNeighborsAfterRemoval.class);
        api.registerHookClass(AlterGround.class);
        api.registerHookClass(AnalogOutput.class);
        api.registerHookClass(AnimalTame.class);
        api.registerHookClass(AnimateTick.class);
        api.registerHookClass(AnvilCraftPost.class);
        api.registerHookClass(AnvilCraftPre.class);
        api.registerHookClass(AnvilDamaged.class);
        api.registerHookClass(AnvilUpdate.class);
        api.registerHookClass(ApplyEnchantments.class);
        api.registerHookClass(ArmPoseTransform.class);
        api.registerHookClass(ArmorHurt.class);
        api.registerHookClass(ArmorStandManipulate.class);
        api.registerHookClass(ArrowLoose.class);
        api.registerHookClass(ArrowNock.class);
        api.registerHookClass(AttackEntity.class);
        api.registerHookClass(BabyEntitySpawn.class);
        api.registerHookClass(BeaconColorMultiplier.class);
        api.registerHookClass(BeaconStateChange.class);
        api.registerHookClass(BellRing.class);
        api.registerHookClass(BiomeColors.class);
        api.registerHookClass(BlockBreakProgressUpdate.class);
        api.registerHookClass(BlockBurn.class);
        api.registerHookClass(BlockChanged.class);
        api.registerHookClass(BlockCloneItem.class);
        api.registerHookClass(BlockCook.class);
        api.registerHookClass(BlockDamageAbort.class);
        api.registerHookClass(BlockDispenseArmor.class);
        api.registerHookClass(BlockDrops.class);
        api.registerHookClass(BlockEntity.class);
        api.registerHookClass(BlockEntityClientTick.class);
        api.registerHookClass(BlockEntityDataReceived.class);
        api.registerHookClass(BlockEntityLoadAdditional.class);
        api.registerHookClass(BlockEntityOnLoad.class);
        api.registerHookClass(BlockEntityRenderBoundingBox.class);
        api.registerHookClass(BlockEntitySaveAdditional.class);
        api.registerHookClass(BlockEntitySubmit.class);
        api.registerHookClass(BlockEntityTick.class);
        api.registerHookClass(BlockEntityTypeAddBlocks.class);
        api.registerHookClass(BlockEntityUpdateTag.class);
        api.registerHookClass(BlockEntityViewDistance.class);
        api.registerHookClass(BlockExtraModels.class);
        api.registerHookClass(BlockJumpFactor.class);
        api.registerHookClass(BlockSpeedFactor.class);
        api.registerHookClass(BlockFade.class);
        api.registerHookClass(BlockFailedDispense.class);
        api.registerHookClass(BlockForm.class);
        api.registerHookClass(BlockGrowFeature.class);
        api.registerHookClass(BlockHighlight.class);
        api.registerHookClass(BlockIgnite.class);
        api.registerHookClass(BlockInteractionRange.class);
        api.registerHookClass(FallOn.class);
        api.registerHookClass(BounceOn.class);
        api.registerHookClass(BlockLockCheck.class);
        api.registerHookClass(OnPlace.class);
        api.registerHookClass(BlockPathType.class);
        api.registerHookClass(BlockReceiveGame.class);
        api.registerHookClass(BlockRenderVisibility.class);
        api.registerHookClass(BlockShearEntity.class);
        api.registerHookClass(BlockSignal.class);
        api.registerHookClass(BlockSpread.class);
        api.registerHookClass(IsSlimeBlock.class);
        api.registerHookClass(IsStickyBlock.class);
        api.registerHookClass(CanStickTo.class);
        api.registerHookClass(BlockToolModification.class);
        api.registerHookClass(UseItemOn.class);
        api.registerHookClass(UseWithoutItem.class);
        api.registerHookClass(Blocks.class);
        api.registerHookClass(Bonemeal.class);
        api.registerHookClass(BossBar.class);
        api.registerHookClass(BounceRestitution.class);
        api.registerHookClass(BreakBlock.class);
        api.registerHookClass(BreakProgressPositions.class);
        api.registerHookClass(BrewingFuel.class);
        api.registerHookClass(BrewingStart.class);
        api.registerHookClass(BroadcastMessage.class);
        api.registerHookClass(BucketEmpty.class);
        api.registerHookClass(BuildCreativeModeTabContents.class);
        api.registerHookClass(CalculatePlayerTurn.class);
        api.registerHookClass(CameraDistance.class);
        api.registerHookClass(CameraPosition.class);
        api.registerHookClass(CameraReadNote0.class);
        api.registerHookClass(CameraSubmersion.class);
        api.registerHookClass(CameraTypeCycle.class);
        api.registerHookClass(CampfireStart.class);
        api.registerHookClass(CanBeConnectedTo.class);
        api.registerHookClass(CanBeHydrated.class);
        api.registerHookClass(CanContinueSleeping.class);
        api.registerHookClass(CanContinueUsing.class);
        api.registerHookClass(CanDropFromExplosion.class);
        api.registerHookClass(CanEat.class);
        api.registerHookClass(CanEntityDestroy.class);
        api.registerHookClass(CanEquip.class);
        api.registerHookClass(CanFitInsideContainerItems.class);
        api.registerHookClass(CanGrindstoneRepair.class);
        api.registerHookClass(CanHarvestBlock.class);
        api.registerHookClass(CanPerformAction.class);
        api.registerHookClass(CanPlaceItem.class);
        api.registerHookClass(CanPlaceLiquid.class);
        api.registerHookClass(CanPlayerSleep.class);
        api.registerHookClass(CanRiderInteract.class);
        api.registerHookClass(CanStartSwimming.class);
        api.registerHookClass(CanSurvive.class);
        api.registerHookClass(CanSustainPlant.class);
        api.registerHookClass(CanTakeItemThroughFace.class);
        api.registerHookClass(ChatRecipient.class);
        api.registerHookClass(ChatSuggestionApplied.class);
        api.registerHookClass(ChunkDataLoad.class);
        api.registerHookClass(ChunkDataSave.class);
        api.registerHookClass(ChunkLoad.class);
        api.registerHookClass(ChunkRefsNote0.class);
        api.registerHookClass(ChunkTicketLevelUpdated.class);
        api.registerHookClass(ChunkUnload.class);
        api.registerHookClass(ChunkWatch.class);
        api.registerHookClass(ChunkSent.class);
        api.registerHookClass(ChunkUnwatch.class);
        api.registerHookClass(ClientAttackTarget.class);
        api.registerHookClass(ClientBlockChanged.class);
        api.registerHookClass(ClientBreakProgress.class);
        api.registerHookClass(ClientChat.class);
        api.registerHookClass(ClientChatReceived.class);
        api.registerHookClass(ClientChunkLoad.class);
        api.registerHookClass(ClientChunkUnload.class);
        api.registerHookClass(ClientFireworks.class);
        api.registerHookClass(WindowFocused.class);
        api.registerHookClass(ClientIdentity.class);
        api.registerHookClass(ClientInformationUpdated.class);
        api.registerHookClass(InputOptions.class);
        api.registerHookClass(ClientLevelLoad.class);
        api.registerHookClass(ClientLevelUnload.class);
        api.registerHookClass(ClientMiningPredict.class);
        api.registerHookClass(ClientOptionsNote0.class);
        api.registerHookClass(ClientPacket.class);
        api.registerHookClass(ClientPacketSend.class);
        api.registerHookClass(ClientParticleAdd.class);
        api.registerHookClass(ClientParticles.class);
        api.registerHookClass(ClientPauseChangePre.class);
        api.registerHookClass(ClientPauseChangePost.class);
        api.registerHookClass(ClientPick.class);
        api.registerHookClass(ClientPlayerChangeGameType.class);
        api.registerHookClass(ClientPlayerClone.class);
        api.registerHookClass(ClientPlayerLoggingIn.class);
        api.registerHookClass(ClientPlayerLoggingOut.class);
        api.registerHookClass(ClientResourcesReloaded.class);
        api.registerHookClass(MenuBackground.class);
        api.registerHookClass(ClientServer.class);
        api.registerHookClass(ClientSetup.class);
        api.registerHookClass(ClientStopped.class);
        api.registerHookClass(ClientStopping.class);
        api.registerHookClass(ClientTakeItemEntity.class);
        api.registerHookClass(ClientTickPost.class);
        api.registerHookClass(ClientTickPre.class);
        api.registerHookClass(CloneItemStack.class);
        api.registerHookClass(CollisionShape.class);
        api.registerHookClass(UpdateShape.class);
        api.registerHookClass(ComponentHover.class);
        api.registerHookClass(ComponentTypes.class);
        api.registerHookClass(CompostItem.class);
        api.registerHookClass(ComputeCameraAngles.class);
        api.registerHookClass(ComputeFogColor.class);
        api.registerHookClass(ComputeFov.class);
        api.registerHookClass(ComputeFovModifier.class);
        api.registerHookClass(ConnectsTo.class);
        api.registerHookClass(ConsoleLine.class);
        api.registerHookClass(ConsumeEffect.class);
        api.registerHookClass(ContainedFluid.class);
        api.registerHookClass(ContainerLootFilled.class);
        api.registerHookClass(ContainerOpened.class);
        api.registerHookClass(ContentsChanged.class);
        api.registerHookClass(CrafterCraft.class);
        api.registerHookClass(CraftingRemainder.class);
        api.registerHookClass(CreateFluidSource.class);
        api.registerHookClass(CreateSkullModels.class);
        api.registerHookClass(CreateSpawnPosition.class);
        api.registerHookClass(CreativeSlot.class);
        api.registerHookClass(CreatorModId.class);
        api.registerHookClass(CreeperIgnite.class);
        api.registerHookClass(CreeperPower.class);
        api.registerHookClass(CriticalHit.class);
        api.registerHookClass(CropGrowPre.class);
        api.registerHookClass(CropGrowPost.class);
        api.registerHookClass(CustomClickAction.class);
        api.registerHookClass(ModifyCustomSpawners.class);
        api.registerHookClass(CustomizeBossEventProgress.class);
        api.registerHookClass(CustomizeChatOverlay.class);
        api.registerHookClass(DamageItem.class);
        api.registerHookClass(DataMapsUpdated.class);
        api.registerHookClass(DataPackFiles.class);
        api.registerHookClass(DatapackSync.class);
        api.registerHookClass(DefaultComponentsBound.class);
        api.registerHookClass(DestroyProgress.class);
        api.registerHookClass(DifficultyChanged.class);
        api.registerHookClass(DispenseItem.class);
        api.registerHookClass(DispenseMethod.class);
        api.registerHookClass(DragonFightTick.class);
        api.registerHookClass(DragonFightWon.class);
        api.registerHookClass(DragonRespawnStage.class);
        api.registerHookClass(DrawContext.class);
        api.registerHookClass(BlockEntityDrawContext.class);
        api.registerHookClass(EffectParticleModification.class);
        api.registerHookClass(Emissive.class);
        api.registerHookClass(EmptyContents.class);
        api.registerHookClass(EnchantItem.class);
        api.registerHookClass(EnchantPowerBonus.class);
        api.registerHookClass(EnchantedBlockLoot.class);
        api.registerHookClass(EnchantedEntityLoot.class);
        api.registerHookClass(EnchantmentLevelSet.class);
        api.registerHookClass(EndCrystalDestroyed.class);
        api.registerHookClass(EnderEntityTeleport.class);
        api.registerHookClass(EndermanAnger.class);
        api.registerHookClass(EnderPearlTeleport.class);
        api.registerHookClass(EntitiesLoad.class);
        api.registerHookClass(EntitiesUnload.class);
        api.registerHookClass(EntityBreakDoor.class);
        api.registerHookClass(EntityBreed.class);
        api.registerHookClass(EntityChangeBlock.class);
        api.registerHookClass(EntityChangeBlockPre.class);
        api.registerHookClass(EntityConstructing.class);
        api.registerHookClass(EntityDropItem.class);
        api.registerHookClass(EntityEnterBlock.class);
        api.registerHookClass(EntityEnterLoveMode.class);
        api.registerHookClass(EntityEnteringSection.class);
        api.registerHookClass(EntityInside.class);
        api.registerHookClass(EntityInteract.class);
        api.registerHookClass(EntityInteractSpecific.class);
        api.registerHookClass(EntityInvulnerabilityCheck.class);
        api.registerHookClass(PlayerTickPre.class);
        api.registerHookClass(PlayerTickPost.class);
        api.registerHookClass(EntityJoinLevel.class);
        api.registerHookClass(EntityLeaveLevel.class);
        api.registerHookClass(EntityMobGriefing.class);
        api.registerHookClass(EntityMove.class);
        api.registerHookClass(EntityOutline.class);
        api.registerHookClass(EntityPlace.class);
        api.registerHookClass(EntityPortal.class);
        api.registerHookClass(EntityPoseChange.class);
        api.registerHookClass(EntitySize.class);
        api.registerHookClass(EntityStruckByLightning.class);
        api.registerHookClass(EntityTame.class);
        api.registerHookClass(EntityTeleport.class);
        api.registerHookClass(EntityTickPost.class);
        api.registerHookClass(EntityTickPre.class);
        api.registerHookClass(EntityToggleGlide.class);
        api.registerHookClass(EntityTravelToDimension.class);
        api.registerHookClass(EntityUnleash.class);
        api.registerHookClass(ExpBottle.class);
        api.registerHookClass(ExpDrop.class);
        api.registerHookClass(ExperienceOrbCanMerge.class);
        api.registerHookClass(ExperienceOrbMerge.class);
        api.registerHookClass(ExplosionDetonate.class);
        api.registerHookClass(ExplosionKnockback.class);
        api.registerHookClass(ExplosionPrime.class);
        api.registerHookClass(ExplosionResistance.class);
        api.registerHookClass(ExplosionStart.class);
        api.registerHookClass(ExtendPoiTypes.class);
        api.registerHookClass(ExtractBlockScreenEffect.class);
        api.registerHookClass(FallingTick.class);
        api.registerHookClass(FarmlandTrample.class);
        api.registerHookClass(FenceGateInWall.class);
        api.registerHookClass(FillBucket.class);
        api.registerHookClass(FinalizeSpawn.class);
        api.registerHookClass(FireOdds.class);
        api.registerHookClass(FireworkExplode.class);
        api.registerHookClass(FishingMedium.class);
        api.registerHookClass(FlipFrame.class);
        api.registerHookClass(FluidFlow.class);
        api.registerHookClass(FluidLevelChange.class);
        api.registerHookClass(FluidPassage.class);
        api.registerHookClass(FluidPlaceBlock.class);
        api.registerHookClass(FluidRules.class);
        api.registerHookClass(FluidTick.class);
        api.registerHookClass(FluidTooltip.class);
        api.registerHookClass(FoodLevelChanged.class);
        api.registerHookClass(FrameGraphContext.class);
        api.registerHookClass(FrameGraphSetup.class);
        api.registerHookClass(FramerateLimit.class);
        api.registerHookClass(Friction.class);
        api.registerHookClass(FurnaceBurn.class);
        api.registerHookClass(FurnaceSmelt.class);
        api.registerHookClass(FurnaceStartSmelt.class);
        api.registerHookClass(GameRuleChanged.class);
        api.registerHookClass(GameShuttingDown.class);
        api.registerHookClass(GatherEffectScreenTooltips.class);
        api.registerHookClass(GatherSkippedAttributeTooltips.class);
        api.registerHookClass(GazeDisguise.class);
        api.registerHookClass(GeneralEntityHurt.class);
        api.registerHookClass(GeneralEntityTick.class);
        api.registerHookClass(GetArmPose.class);
        api.registerHookClass(GetEnchantmentLevel.class);
        api.registerHookClass(GrindstonePlace.class);
        api.registerHookClass(GrindstoneTake.class);
        api.registerHookClass(GuiLayerPost.class);
        api.registerHookClass(GuiLayerPre.class);
        api.registerHookClass(HandDrawn.class);
        api.registerHookClass(HangingBreak.class);
        api.registerHookClass(HangingPlace.class);
        api.registerHookClass(HasAnalogOutput.class);
        api.registerHookClass(HeldItemTint.class);
        api.registerHookClass(HighlightTip.class);
        api.registerHookClass(HopperInventorySearch.class);
        api.registerHookClass(HopperPickupItem.class);
        api.registerHookClass(PlayerSendMap.class);
        api.registerHookClass(HotbarAttackIndicatorProgress.class);
        api.registerHookClass(HumanoidSetupAnim.class);
        api.registerHookClass(HurtEnemy.class);
        api.registerHookClass(IgnitedByLava.class);
        api.registerHookClass(Ingredient.class);
        api.registerHookClass(InputKey.class);
        api.registerHookClass(ProjectileImpact.class);
        api.registerHookClass(EntityMount.class);
        api.registerHookClass(InteractionKeyMappingTriggered.class);
        api.registerHookClass(InventoryBlockStart.class);
        api.registerHookClass(InventoryMoveItem.class);
        api.registerHookClass(InventoryTick.class);
        api.registerHookClass(IsBonemealSuccess.class);
        api.registerHookClass(IsCombineRepairable.class);
        api.registerHookClass(IsFertile.class);
        api.registerHookClass(IsFireSource.class);
        api.registerHookClass(IsLadder.class);
        api.registerHookClass(IsNotReplaceableByPickAction.class);
        api.registerHookClass(IsPathfindable.class);
        api.registerHookClass(IsPiglinCurrency.class);
        api.registerHookClass(IsPossibleToRespawnIn.class);
        api.registerHookClass(IsPrimaryItemFor.class);
        api.registerHookClass(IsScaffolding.class);
        api.registerHookClass(IsShearable.class);
        api.registerHookClass(IsSignalSource.class);
        api.registerHookClass(IsValidBonemealTarget.class);
        api.registerHookClass(IsValidBookShelf.class);
        api.registerHookClass(ItemAfterVerticalCollision.class);
        api.registerHookClass(OnLeftClickEntity.class);
        api.registerHookClass(OnEntitySwing.class);
        api.registerHookClass(ItemAttributeModifier.class);
        api.registerHookClass(ItemBar.class);
        api.registerHookClass(ItemComponentsNote0.class);
        api.registerHookClass(ItemComponentsNote1.class);
        api.registerHookClass(ItemComponentsNote2.class);
        api.registerHookClass(ItemComponentsNote3.class);
        api.registerHookClass(ItemComponentsNote4.class);
        api.registerHookClass(CauldronLevelChanged.class);
        api.registerHookClass(ItemConsumptionTeleport.class);
        api.registerHookClass(ItemCrafted.class);
        api.registerHookClass(ItemDecorations.class);
        api.registerHookClass(ItemDestroyed.class);
        api.registerHookClass(ItemExpire.class);
        api.registerHookClass(ItemFished.class);
        api.registerHookClass(ItemInteractMob.class);
        api.registerHookClass(ItemModelProperty.class);
        api.registerHookClass(ItemName.class);
        api.registerHookClass(ItemPickedUp.class);
        api.registerHookClass(ItemPickedUpPost.class);
        api.registerHookClass(ItemSmelted.class);
        api.registerHookClass(ItemSpawn.class);
        api.registerHookClass(ItemStackedOnOther.class);
        api.registerHookClass(ItemTooltip.class);
        api.registerHookClass(ItemToss.class);
        api.registerHookClass(Items.class);
        api.registerHookClass(KeyMappingPre.class);
        api.registerHookClass(LeavesDecay.class);
        api.registerHookClass(LeftClickBlock.class);
        api.registerHookClass(LeftClickEmpty.class);
        api.registerHookClass(LevelBlockWritesNote0.class);
        api.registerHookClass(LevelBlockWritesNote1.class);
        api.registerHookClass(LevelLoad.class);
        api.registerHookClass(LevelReadsNote0.class);
        api.registerHookClass(LevelReadsNote1.class);
        api.registerHookClass(LevelReadsNote3.class);
        api.registerHookClass(LevelReadsNote2.class);
        api.registerHookClass(LevelReadsNote4.class);
        api.registerHookClass(LevelReadsNote5.class);
        api.registerHookClass(LevelSave.class);
        api.registerHookClass(PlayLevelSoundAtPosition.class);
        api.registerHookClass(PlayLevelSoundAtEntity.class);
        api.registerHookClass(LevelTickPost.class);
        api.registerHookClass(LevelTickPre.class);
        api.registerHookClass(LevelUnload.class);
        api.registerHookClass(LightEmission.class);
        api.registerHookClass(LightningStrike.class);
        api.registerHookClass(LivingBreathe.class);
        api.registerHookClass(LivingChangeTarget.class);
        api.registerHookClass(LivingConversionPost.class);
        api.registerHookClass(LivingConversionPre.class);
        api.registerHookClass(LivingDamagePost.class);
        api.registerHookClass(LivingDamagePre.class);
        api.registerHookClass(LivingDeath.class);
        api.registerHookClass(LivingDeathMessage.class);
        api.registerHookClass(LivingDeathPost.class);
        api.registerHookClass(LivingDeathProtection.class);
        api.registerHookClass(LivingDestroyBlock.class);
        api.registerHookClass(LivingDrops.class);
        api.registerHookClass(GetEquipmentDropChance.class);
        api.registerHookClass(LivingDrown.class);
        api.registerHookClass(LivingEntityUseItemFinish.class);
        api.registerHookClass(LivingEntityUseItemStart.class);
        api.registerHookClass(LivingEntityUseItemStop.class);
        api.registerHookClass(LivingEntityUseItemTick.class);
        api.registerHookClass(LivingEquipmentChange.class);
        api.registerHookClass(LivingExperienceDrop.class);
        api.registerHookClass(LivingFall.class);
        api.registerHookClass(LivingGetProjectile.class);
        api.registerHookClass(LivingHeal.class);
        api.registerHookClass(LivingIncomingDamage.class);
        api.registerHookClass(LivingJump.class);
        api.registerHookClass(LivingKnockback.class);
        api.registerHookClass(LivingModelPosed.class);
        api.registerHookClass(LivingJumpPower.class);
        api.registerHookClass(LivingSpeed.class);
        api.registerHookClass(LivingFlyingSpeed.class);
        api.registerHookClass(LivingShieldBlock.class);
        api.registerHookClass(LivingTravel.class);
        api.registerHookClass(LivingTravelMoved.class);
        api.registerHookClass(LivingUseTotem.class);
        api.registerHookClass(LivingVisibility.class);
        api.registerHookClass(LootDrops.class);
        api.registerHookClass(LootTableLoad.class);
        api.registerHookClass(MakesOpenTrapdoorAboveClimbable.class);
        api.registerHookClass(MakesPiglinsNeutral.class);
        api.registerHookClass(MapColor.class);
        api.registerHookClass(MapDecorationTypes.class);
        api.registerHookClass(MapDecorations.class);
        api.registerHookClass(MayPlaceOn.class);
        api.registerHookClass(MenuButton.class);
        api.registerHookClass(MenuButtonValid.class);
        api.registerHookClass(MenuClicked.class);
        api.registerHookClass(MenuExtraData.class);
        api.registerHookClass(MenuLinks.class);
        api.registerHookClass(MenuPickAll.class);
        api.registerHookClass(MenuQuickMove.class);
        api.registerHookClass(MenuRemoved.class);
        api.registerHookClass(MenuSlotChanged.class);
        api.registerHookClass(MenuSlotRules.class);
        api.registerHookClass(MenuSlotTake.class);
        api.registerHookClass(MenuStillValid.class);
        api.registerHookClass(MenuTransfer.class);
        api.registerHookClass(MinecartPass.class);
        api.registerHookClass(Mirror.class);
        api.registerHookClass(MobDespawn.class);
        api.registerHookClass(MobEffectApplicable.class);
        api.registerHookClass(MobEffectAdded.class);
        api.registerHookClass(MobEffectExpired.class);
        api.registerHookClass(MobEffectRemove.class);
        api.registerHookClass(MobSpawnPlacementCheck.class);
        api.registerHookClass(MobSpawnPositionCheck.class);
        api.registerHookClass(MobSplit.class);
        api.registerHookClass(ModContainerViewers.class);
        api.registerHookClass(ModMismatch.class);
        api.registerHookClass(ModelBakingCompleted.class);
        api.registerHookClass(ModifyDefaultComponents.class);
        api.registerHookClass(MoistureChange.class);
        api.registerHookClass(MouseButtonPost.class);
        api.registerHookClass(MouseButtonPre.class);
        api.registerHookClass(MouseScrolling.class);
        api.registerHookClass(MovementInputUpdate.class);
        api.registerHookClass(MuffleSoundsNote.class);
        api.registerHookClass(Music.class);
        api.registerHookClass(MusicLayers.class);
        api.registerHookClass(MustSurvive.class);
        api.registerHookClass(NoteBlockChange.class);
        api.registerHookClass(PotentialSpawns.class);
        api.registerHookClass(VillageSiege.class);
        api.registerHookClass(NeighborChanged.class);
        api.registerHookClass(NeighborNotify.class);
        api.registerHookClass(NoteBlockPlay.class);
        api.registerHookClass(Prepare.class);
        api.registerHookClass(General.class);
        api.registerHookClass(Capabilities.class);
        api.registerHookClass(WorldEdits.class);
        api.registerHookClass(OnBlockExploded.class);
        api.registerHookClass(OnBlockPlacedBy.class);
        api.registerHookClass(OnBlockStateChange.class);
        api.registerHookClass(OnCaughtFire.class);
        api.registerHookClass(OnChunkUnloaded.class);
        api.registerHookClass(OnDestroyedByPlayer.class);
        api.registerHookClass(OnDestroyedByPushReaction.class);
        api.registerHookClass(OnDroppedByPlayer.class);
        api.registerHookClass(ApplyEffectTick.class);
        api.registerHookClass(OnEffectAdded.class);
        api.registerHookClass(OnEntityItemUpdate.class);
        api.registerHookClass(OnItemUseFirst.class);
        api.registerHookClass(OnNeighborChange.class);
        api.registerHookClass(OnSheared.class);
        api.registerHookClass(OnStopUsing.class);
        api.registerHookClass(OnTreeGrow.class);
        api.registerHookClass(OnUseTick.class);
        api.registerHookClass(OpenChat.class);
        api.registerHookClass(PanelEvent.class);
        api.registerHookClass(PerformBonemeal.class);
        api.registerHookClass(PermissionsChanged.class);
        api.registerHookClass(PickupXp.class);
        api.registerHookClass(PistonCarriesBlockEntity.class);
        api.registerHookClass(PistonPre.class);
        api.registerHookClass(PistonPost.class);
        api.registerHookClass(PistonPushReaction.class);
        api.registerHookClass(PlaceLiquid.class);
        api.registerHookClass(PlacementContext.class);
        api.registerHookClass(PlayBreakSound.class);
        api.registerHookClass(PlayHitSound.class);
        api.registerHookClass(PlayerAdvancementDone.class);
        api.registerHookClass(PlayerAdvancementProgress.class);
        api.registerHookClass(PlayerArmSwing.class);
        api.registerHookClass(PlayerAttackCooldownReset.class);
        api.registerHookClass(PlayerBedEnter.class);
        api.registerHookClass(PlayerBedLeave.class);
        api.registerHookClass(PlayerBots.class);
        api.registerHookClass(PlayerBreakSpeed.class);
        api.registerHookClass(PlayerBrewedPotion.class);
        api.registerHookClass(PlayerBucketEntity.class);
        api.registerHookClass(PlayerBundleItemSelect.class);
        api.registerHookClass(PlayerChangeBeaconEffect.class);
        api.registerHookClass(PlayerChangedDimension.class);
        api.registerHookClass(PlayerClientBrandNote0.class);
        api.registerHookClass(PlayerClientLoadedWorld.class);
        api.registerHookClass(PlayerClone.class);
        api.registerHookClass(PlayerCommand.class);
        api.registerHookClass(PlayerCommandsSent.class);
        api.registerHookClass(PlayerContainerClose.class);
        api.registerHookClass(PlayerContainerOpen.class);
        api.registerHookClass(PlayerDeepSleep.class);
        api.registerHookClass(PlayerDestroyItem.class);
        api.registerHookClass(PlayerDestroyedBlock.class);
        api.registerHookClass(PlayerEditBook.class);
        api.registerHookClass(PlayerEggThrow.class);
        api.registerHookClass(PlayerElytraBoost.class);
        api.registerHookClass(PlayerEnchantItem.class);
        api.registerHookClass(PlayerExpCooldownChange.class);
        api.registerHookClass(PlayerFish.class);
        api.registerHookClass(PlayerFlowerPotManipulate.class);
        api.registerHookClass(PlayerFlyableFall.class);
        api.registerHookClass(PlayerGameModeChanged.class);
        api.registerHookClass(PlayerHandshake.class);
        api.registerHookClass(PlayerHarvestCheck.class);
        api.registerHookClass(PlayerHeartType.class);
        api.registerHookClass(PlayerInput.class);
        api.registerHookClass(PlayerInsertLecternBook.class);
        api.registerHookClass(PlayerInventoryChanged.class);
        api.registerHookClass(PlayerInventoryOpsNote0.class);
        api.registerHookClass(PlayerItemCooldown.class);
        api.registerHookClass(PlayerItemFrameChange.class);
        api.registerHookClass(PlayerItemMend.class);
        api.registerHookClass(PlayerItemSmithed.class);
        api.registerHookClass(PlayerKicked.class);
        api.registerHookClass(PlayerLecternPageChange.class);
        api.registerHookClass(PlayerLevelChange.class);
        api.registerHookClass(PlayerLoadFromFile.class);
        api.registerHookClass(PlayerLoggedIn.class);
        api.registerHookClass(PlayerLoggedOut.class);
        api.registerHookClass(PlayerLogin.class);
        api.registerHookClass(PlayerLoginProfile.class);
        api.registerHookClass(PlayerLoomPatternSelect.class);
        api.registerHookClass(PlayerMapFilled.class);
        api.registerHookClass(PlayerMove.class);
        api.registerHookClass(PlayerNameEntity.class);
        api.registerHookClass(PlayerNameFormat.class);
        api.registerHookClass(PlayerOpenSign.class);
        api.registerHookClass(PlayerPassageCross.class);
        api.registerHookClass(PlayerPickItem.class);
        api.registerHookClass(PlayerPickupArrow.class);
        api.registerHookClass(PlayerPong.class);
        api.registerHookClass(PlayerRecipeBookClick.class);
        api.registerHookClass(PlayerRecipeBookSettingsChange.class);
        api.registerHookClass(PlayerRecipeDiscovered.class);
        api.registerHookClass(PlayerRespawnPosition.class);
        api.registerHookClass(PlayerRespawned.class);
        api.registerHookClass(PlayerRiptide.class);
        api.registerHookClass(PlayerSaveToFile.class);
        api.registerHookClass(PlayerSetSpawn.class);
        api.registerHookClass(PlayerShearEntity.class);
        api.registerHookClass(PlayerShieldDisable.class);
        api.registerHookClass(PlayerSpawnPhantoms.class);
        api.registerHookClass(PlayerSprint.class);
        api.registerHookClass(PlayerStartSpectatingEntity.class);
        api.registerHookClass(PlayerStartTracking.class);
        api.registerHookClass(PlayerStatAward.class);
        api.registerHookClass(PlayerStatsNote0.class);
        api.registerHookClass(PlayerStaysOnGroundSurface.class);
        api.registerHookClass(PlayerStonecutterRecipeSelect.class);
        api.registerHookClass(PlayerStopSpectatingEntity.class);
        api.registerHookClass(PlayerStopTracking.class);
        api.registerHookClass(PlayerSwapHands.class);
        api.registerHookClass(PlayerSwapWithEquipmentSlot.class);
        api.registerHookClass(PlayerSwitchHotbarSlotPost.class);
        api.registerHookClass(PlayerSwitchHotbarSlotPre.class);
        api.registerHookClass(PlayerTabListNameFormat.class);
        api.registerHookClass(PlayerTakeLecternBook.class);
        api.registerHookClass(PlayerTeleportEndGateway.class);
        api.registerHookClass(PlayerTeleported.class);
        api.registerHookClass(PlayerToggleEntityAgeLock.class);
        api.registerHookClass(PlayerToggleFlight.class);
        api.registerHookClass(PlayerToggleSneak.class);
        api.registerHookClass(PlayerTurn.class);
        api.registerHookClass(PlayerUnleashEntity.class);
        api.registerHookClass(PlayerVelocity.class);
        api.registerHookClass(PlayerXpChange.class);
        api.registerHookClass(PlayerXpLevelChange.class);
        api.registerHookClass(PortalCreate.class);
        api.registerHookClass(PortalSpawn.class);
        api.registerHookClass(PotionBrewPost.class);
        api.registerHookClass(PotionBrewPre.class);
        api.registerHookClass(PotionSplash.class);
        api.registerHookClass(PreRemoveSideEffects.class);
        api.registerHookClass(PrepareHopperTransfer.class);
        api.registerHookClass(PrepareItemCraft.class);
        api.registerHookClass(PrepareItemEnchant.class);
        api.registerHookClass(PrepareRenderBuffersContext.class);
        api.registerHookClass(PrepareRenderBuffers.class);
        api.registerHookClass(PrepareSmithing.class);
        api.registerHookClass(RaidSpawnWave.class);
        api.registerHookClass(RaidStateChange.class);
        api.registerHookClass(RailCanMakeSlopes.class);
        api.registerHookClass(RailDirection.class);
        api.registerHookClass(RailFlexible.class);
        api.registerHookClass(RailValidShape.class);
        api.registerHookClass(RandomTick.class);
        api.registerHookClass(RecipeBookCategories.class);
        api.registerHookClass(RecipeBookGhost.class);
        api.registerHookClass(RecipeBookPlace.class);
        api.registerHookClass(RecipePropertySets.class);
        api.registerHookClass(RecipeSources.class);
        api.registerHookClass(RecipesReceived.class);
        api.registerHookClass(RefreshCommands.class);
        api.registerHookClass(RegisterBehaviors.class);
        api.registerHookClass(RegisterBlockStateModels.class);
        api.registerHookClass(Color.class);
        api.registerHookClass(RegisterBlockTintSources.class);
        api.registerHookClass(RegisterCauldronFluidContent.class);
        api.registerHookClass(RegisterCauldronInteraction.class);
        api.registerHookClass(RegisterClientCommands.class);
        api.registerHookClass(RegisterClientItemExtensions.class);
        api.registerHookClass(RegisterClientTooltipComponentFactories.class);
        api.registerHookClass(RegisterColorResolvers.class);
        api.registerHookClass(RegisterCommands.class);
        api.registerHookClass(RegisterConfigurationTasks.class);
        api.registerHookClass(RegisterDebugEntries.class);
        api.registerHookClass(RegisterDebugRenderers.class);
        api.registerHookClass(RegisterDimensionTransitionScreen.class);
        api.registerHookClass(RegisterEnchantmentEffects.class);
        api.registerHookClass(Submit.class);
        api.registerHookClass(RegisterEntityLayers.class);
        api.registerHookClass(RegisterEntityRenderers.class);
        api.registerHookClass(RegisterEntitySpectatorShaders.class);
        api.registerHookClass(RegisterFluidModels.class);
        api.registerHookClass(RegisterGameTests.class);
        api.registerHookClass(RegisterGoals.class);
        api.registerHookClass(RegisterGuiLayers.class);
        api.registerHookClass(RegisterItemModels.class);
        api.registerHookClass(RegisterItemTintSources.class);
        api.registerHookClass(RegisterJsonAnimationTypes.class);
        api.registerHookClass(RegisterLayerDefinitions.class);
        api.registerHookClass(RegisterModelLoaders.class);
        api.registerHookClass(RegisterParticleGroups.class);
        api.registerHookClass(RegisterParticleProviders.class);
        api.registerHookClass(RegisterPipelineModifiers.class);
        api.registerHookClass(Title.class);
        api.registerHookClass(RegisterPresetEditors.class);
        api.registerHookClass(RegisterRangeSelectItemModelProperty.class);
        api.registerHookClass(RegisterRenderControls.class);
        api.registerHookClass(RegisterRenderPipelines.class);
        api.registerHookClass(RegisterRenderStateModifiers.class);
        api.registerHookClass(RegisterSelectItemModelProperty.class);
        api.registerHookClass(RegisterSpecialModelRenderer.class);
        api.registerHookClass(RegisterSpriteSources.class);
        api.registerHookClass(RegisterTextureAtlases.class);
        api.registerHookClass(RegisterVillagerProfessions.class);
        api.registerHookClass(ReleaseUsing.class);
        api.registerHookClass(RemoveBlock.class);
        api.registerHookClass(RenderArm.class);
        api.registerHookClass(RenderFog.class);
        api.registerHookClass(RenderFramePost.class);
        api.registerHookClass(RenderFramePre.class);
        api.registerHookClass(RenderGuiPost.class);
        api.registerHookClass(RenderGuiPre.class);
        api.registerHookClass(RenderHand.class);
        api.registerHookClass(RenderItemInFrame.class);
        api.registerHookClass(RenderLevelStageContext.class);
        api.registerHookClass(RenderLevelStage.class);
        api.registerHookClass(RenderLivingPost.class);
        api.registerHookClass(RenderLivingPre.class);
        api.registerHookClass(RenderNameTagCanRender.class);
        api.registerHookClass(RenderNameTagDoRender.class);
        api.registerHookClass(RenderNeeds.class);
        api.registerHookClass(RenderPlayerPost.class);
        api.registerHookClass(RenderPlayerPre.class);
        api.registerHookClass(RenderTooltipGatherComponents.class);
        api.registerHookClass(RenderTooltipPre.class);
        api.registerHookClass(RenderTooltipTexture.class);
        api.registerHookClass(RenderViewTransform.class);
        api.registerHookClass(ResolvePlayerSkin.class);
        api.registerHookClass(ResourcePackStatus.class);
        api.registerHookClass(RespawnPosition.class);
        api.registerHookClass(RiderPosition.class);
        api.registerHookClass(RightClickBlock.class);
        api.registerHookClass(RightClickEmpty.class);
        api.registerHookClass(RightClickItem.class);
        api.registerHookClass(Rotate.class);
        api.registerHookClass(ScreenCharTypedPre.class);
        api.registerHookClass(ScreenClosing.class);
        api.registerHookClass(ScreenExclusionAreas.class);
        api.registerHookClass(ScreenFilesDropped.class);
        api.registerHookClass(ScreenInitPost.class);
        api.registerHookClass(ScreenInitPre.class);
        api.registerHookClass(ScreenMouseButtonPressedPost.class);
        api.registerHookClass(ScreenMouseButtonReleasedPost.class);
        api.registerHookClass(ScreenMouseDraggedPost.class);
        api.registerHookClass(ScreenMouseScrolledPost.class);
        api.registerHookClass(ScreenKeyPressedPost.class);
        api.registerHookClass(ScreenKeyReleasedPost.class);
        api.registerHookClass(ScreenCharTypedPost.class);
        api.registerHookClass(ScreenKeyPressedPre.class);
        api.registerHookClass(ScreenKeyReleasedPre.class);
        api.registerHookClass(ScreenMouseButtonPressedPre.class);
        api.registerHookClass(ScreenMouseButtonReleasedPre.class);
        api.registerHookClass(ScreenMouseDraggedPre.class);
        api.registerHookClass(ScreenMouseMovedPre.class);
        api.registerHookClass(ScreenMouseScrolledPre.class);
        api.registerHookClass(ScreenOpening.class);
        api.registerHookClass(ScreenPointerMotion.class);
        api.registerHookClass(ScreenPreeditPre.class);
        api.registerHookClass(ScreenPreeditPost.class);
        api.registerHookClass(ScreenRenderInventoryMobEffects.class);
        api.registerHookClass(ScreenRenderPost.class);
        api.registerHookClass(ScreenRenderPre.class);
        api.registerHookClass(ScreenRenderBackground.class);
        api.registerHookClass(ScreenRenderForeground.class);
        api.registerHookClass(ScreenRoom.class);
        api.registerHookClass(ScreenTransparentBackground.class);
        api.registerHookClass(Screenshot.class);
        api.registerHookClass(SculkBloom.class);
        api.registerHookClass(SectionVisibility.class);
        api.registerHookClass(ServerAboutToStart.class);
        api.registerHookClass(ServerChat.class);
        api.registerHookClass(ServerLevelEvent.class);
        api.registerHookClass(ServerStarted.class);
        api.registerHookClass(ServerStarting.class);
        api.registerHookClass(ServerStopped.class);
        api.registerHookClass(ServerStopping.class);
        api.registerHookClass(ServerTick.class);
        api.registerHookClass(ServerTickRateChanged.class);
        api.registerHookClass(SetPlacedBy.class);
        api.registerHookClass(SettingChanged.class);
        api.registerHookClass(ShaderParams.class);
        api.registerHookClass(ShouldApplyEffectTickThisTick.class);
        api.registerHookClass(ShouldCauseBlockBreakReset.class);
        api.registerHookClass(ShouldCauseReequipAnimation.class);
        api.registerHookClass(ShouldCheckWeakPower.class);
        api.registerHookClass(ShouldDisplayFluidOverlay.class);
        api.registerHookClass(ShouldHideAdjacentFluidFace.class);
        api.registerHookClass(ShouldRedstoneWireConnectTo.class);
        api.registerHookClass(SleepFinishedTime.class);
        api.registerHookClass(SleepSkipNight.class);
        api.registerHookClass(SleepStatusAnnounce.class);
        api.registerHookClass(SleepersNeeded.class);
        api.registerHookClass(SmokeSource.class);
        api.registerHookClass(PlaySound.class);
        api.registerHookClass(PlaySoundSource.class);
        api.registerHookClass(PlayStreamingSource.class);
        api.registerHookClass(SoundEngineLoad.class);
        api.registerHookClass(SoundPlay.class);
        api.registerHookClass(SoundType.class);
        api.registerHookClass(SpawnChange.class);
        api.registerHookClass(SpawnClusterSize.class);
        api.registerHookClass(SpawnerActive.class);
        api.registerHookClass(SpongeAbsorb.class);
        api.registerHookClass(SpreadPlayersTeleport.class);
        api.registerHookClass(SignChanged.class);
        api.registerHookClass(StandaloneModels.class);
        api.registerHookClass(StateAtViewpoint.class);
        api.registerHookClass(StateForPlacement.class);
        api.registerHookClass(StatefulBlockEntity.class);
        api.registerHookClass(StepOn.class);
        api.registerHookClass(WorldDrawContext.class);
        api.registerHookClass(SubmitCustomGeometry.class);
        api.registerHookClass(SubstituteInlineImages.class);
        api.registerHookClass(SupportsEnchantment.class);
        api.registerHookClass(SweepAttack.class);
        api.registerHookClass(TabComplete.class);
        api.registerHookClass(TagsUpdated.class);
        api.registerHookClass(TargetHit.class);
        api.registerHookClass(TeleportCommand.class);
        api.registerHookClass(TextureAtlasStitched.class);
        api.registerHookClass(TickBlock.class);
        api.registerHookClass(TickTargetMillis.class);
        api.registerHookClass(TickWeatherEffects.class);
        api.registerHookClass(TimeSkip.class);
        api.registerHookClass(TntPrimed.class);
        api.registerHookClass(ToastAdd.class);
        api.registerHookClass(ToolModifiedState.class);
        api.registerHookClass(Tooltip.class);
        api.registerHookClass(TooltipImage.class);
        api.registerHookClass(TradeSelect.class);
        api.registerHookClass(TradeWithVillager.class);
        api.registerHookClass(UseAnimation.class);
        api.registerHookClass(UseDuration.class);
        api.registerHookClass(UseOn.class);
        api.registerHookClass(UseItem.class);
        api.registerHookClass(UseItemOnBlock.class);
        api.registerHookClass(VanillaGameEvent.class);
        api.registerHookClass(VaultChangeState.class);
        api.registerHookClass(VaultLoot.class);
        api.registerHookClass(VehicleCreate.class);
        api.registerHookClass(VehicleDamage.class);
        api.registerHookClass(VehicleDestroy.class);
        api.registerHookClass(VehicleMoved.class);
        api.registerHookClass(ViewedLevelSound.class);
        api.registerHookClass(Visuals.class);
        api.registerHookClass(WeakChanges.class);
        api.registerHookClass(WeatherChange.class);
        api.registerHookClass(WhitelistStateUpdate.class);
        api.registerHookClass(WindBurst.class);
        api.registerHookClass(WindowResize.class);
        api.registerHookClass(WorldBorder.class);
        api.registerHookClass(WorldBorderBoundsChangeFinish.class);
        api.registerHookClass(WorldBorderBoundsChanged.class);
        api.registerHookClass(WorldBorderCenterChanged.class);
        api.registerHookClass(WorldDrawn.class);
        api.registerHookClass(WorldSaveStart.class);
        api.registerHookClass(WorldSaved.class);
        api.registerHookClass(WorldSeed.class);
        api.registerHookClass(WorldViewDrawn.class);
        api.registerHookClass(WorldViews.class);
        api.registerHookClass(XpOrbTargeting.class);
        api.registerHookClass(XpRepairRatio.class);
    }
}