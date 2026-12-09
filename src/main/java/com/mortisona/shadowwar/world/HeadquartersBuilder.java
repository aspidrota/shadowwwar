package com.mortisona.shadowwar.world;

import com.mortisona.shadowwar.block.ShadowWarBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.Heightmap;
import net.minecraft.server.world.ServerWorld;

public final class HeadquartersBuilder {
    private static final int RADIUS = 25;
    private static final int UPDATE_FLAGS = Block.NOTIFY_LISTENERS;

    private HeadquartersBuilder() {}

    public static BlockPos build(ServerWorld world, BlockPos requested) {
        BlockPos anchor = findLand(world, requested);
        if (anchor == null) return null;

        int x = anchor.getX();
        int y = anchor.getY();
        int z = anchor.getZ();

        // The build occupies a 51 x 51 surface footprint and a 45 x 45 underground shell.
        clear(world, x - RADIUS, y, z - RADIUS, x + RADIUS, y + 16, z + RADIUS);
        buildCourtyard(world, x, y, z);
        buildMainHall(world, x, y, z);
        buildSideBuildings(world, x, y, z);
        buildTrainingYard(world, x, y, z);
        buildWatchTowers(world, x, y, z);
        buildSignalTower(world, x, y, z);
        buildUndergroundLevel(world, x, y - 9, z, 1);
        buildUndergroundLevel(world, x, y - 20, z, 2);
        buildUndergroundLevel(world, x, y - 31, z, 3);
        buildLiftShaft(world, x, y, z);
        addInteriorDetails(world, x, y, z);

        world.setBlockState(new BlockPos(x - 14, y - 19, z - 12), ShadowWarBlocks.ARCHIVE_TERMINAL.getDefaultState(), UPDATE_FLAGS);
        world.setBlockState(new BlockPos(x + 17, y + 9, z - 17), ShadowWarBlocks.SIGNAL_CONSOLE.getDefaultState(), UPDATE_FLAGS);
        world.setBlockState(new BlockPos(x + 17, y, z + 2), ShadowWarBlocks.SUPPLY_CACHE.getDefaultState(), UPDATE_FLAGS);
        world.setBlockState(new BlockPos(x - 8, y, z + 16), ShadowWarBlocks.TRAINING_POST.getDefaultState(), UPDATE_FLAGS);
        world.setBlockState(new BlockPos(x - 15, y - 30, z - 12), ShadowWarBlocks.OPERATIONS_BOARD.getDefaultState(), UPDATE_FLAGS);
        return anchor;
    }

    private static BlockPos findLand(ServerWorld world, BlockPos requested) {
        for (int radius = 0; radius <= 18; radius++) {
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (Math.max(Math.abs(dx), Math.abs(dz)) != radius) continue;
                    int x = requested.getX() + dx;
                    int z = requested.getZ() + dz;
                    int y = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, x, z);
                    if (y <= world.getBottomY() + 40 || y >= world.getTopY() - 18) continue;
                    BlockPos ground = new BlockPos(x, y - 1, z);
                    BlockState state = world.getBlockState(ground);
                    if (state.isAir() || !state.getFluidState().isEmpty() || !state.isSolidBlock(world, ground)) continue;
                    return new BlockPos(x, y, z);
                }
            }
        }
        return null;
    }

    private static void buildCourtyard(ServerWorld world, int x, int y, int z) {
        fill(world, x - RADIUS, y - 1, z - RADIUS, x + RADIUS, y - 1, z + RADIUS, Blocks.STONE_BRICKS);
        fill(world, x - RADIUS, y, z - RADIUS, x + RADIUS, y + 4, z - RADIUS, Blocks.DEEPSLATE_BRICKS);
        fill(world, x - RADIUS, y, z + RADIUS, x + RADIUS, y + 4, z + RADIUS, Blocks.DEEPSLATE_BRICKS);
        fill(world, x - RADIUS, y, z - RADIUS, x - RADIUS, y + 4, z + RADIUS, Blocks.DEEPSLATE_BRICKS);
        fill(world, x + RADIUS, y, z - RADIUS, x + RADIUS, y + 4, z + RADIUS, Blocks.DEEPSLATE_BRICKS);

        // Main gate and the road leading to the keep.
        clear(world, x - 3, y, z + RADIUS, x + 3, y + 4, z + RADIUS);
        fill(world, x - 2, y - 1, z - RADIUS + 1, x + 2, y - 1, z + RADIUS - 1, Blocks.POLISHED_ANDESITE);
        fill(world, x - 1, y - 1, z - 4, x + 1, y - 1, z + 4, Blocks.DEEPSLATE_TILES);

        // A restrained courtyard fountain and four lamps.
        fill(world, x - 3, y - 1, z + 5, x + 3, y - 1, z + 11, Blocks.POLISHED_DIORITE);
        fill(world, x - 2, y, z + 6, x + 2, y, z + 10, Blocks.QUARTZ_BRICKS);
        fill(world, x - 1, y + 1, z + 7, x + 1, y + 1, z + 9, Blocks.WATER);
        world.setBlockState(new BlockPos(x, y + 1, z + 8), Blocks.SEA_LANTERN.getDefaultState(), UPDATE_FLAGS);
        for (int[] offset : new int[][]{{-9, 7}, {9, 7}, {-9, 18}, {9, 18}}) {
            world.setBlockState(new BlockPos(x + offset[0], y + 2, z + offset[1]), Blocks.LANTERN.getDefaultState(), UPDATE_FLAGS);
        }

        // The courtyard perimeter is capped with stone slabs and short watch positions.
        fill(world, x - RADIUS, y + 5, z - RADIUS, x + RADIUS, y + 5, z - RADIUS, Blocks.DEEPSLATE_BRICK_SLAB);
        fill(world, x - RADIUS, y + 5, z + RADIUS, x + RADIUS, y + 5, z + RADIUS, Blocks.DEEPSLATE_BRICK_SLAB);
        fill(world, x - RADIUS, y + 5, z - RADIUS, x - RADIUS, y + 5, z + RADIUS, Blocks.DEEPSLATE_BRICK_SLAB);
        fill(world, x + RADIUS, y + 5, z - RADIUS, x + RADIUS, y + 5, z + RADIUS, Blocks.DEEPSLATE_BRICK_SLAB);
    }

    private static void buildMainHall(ServerWorld world, int x, int y, int z) {
        fill(world, x - 12, y - 1, z - 23, x + 12, y - 1, z - 3, Blocks.POLISHED_DEEPSLATE);
        fill(world, x - 12, y + 1, z - 23, x - 11, y + 8, z - 3, Blocks.DEEPSLATE_BRICKS);
        fill(world, x + 11, y + 1, z - 23, x + 12, y + 8, z - 3, Blocks.DEEPSLATE_BRICKS);
        fill(world, x - 12, y + 1, z - 23, x + 12, y + 8, z - 22, Blocks.DEEPSLATE_BRICKS);
        fill(world, x - 12, y + 1, z - 3, x - 3, y + 8, z - 3, Blocks.DEEPSLATE_BRICKS);
        fill(world, x + 3, y + 1, z - 3, x + 12, y + 8, z - 3, Blocks.DEEPSLATE_BRICKS);
        fill(world, x - 12, y + 9, z - 23, x + 12, y + 9, z - 3, Blocks.DEEPSLATE_TILES);

        // Entry colonnade, high windows and a simple raised dais.
        for (int px : new int[]{-9, -3, 3, 9}) {
            for (int pz : new int[]{-20, -14, -8}) {
                fill(world, x + px, y + 1, z + pz, x + px, y + 7, z + pz, Blocks.POLISHED_DEEPSLATE);
            }
        }
        for (int px : new int[]{-11, 11}) {
            for (int py = 3; py <= 6; py++) {
                world.setBlockState(new BlockPos(x + px, y + py, z - 12), Blocks.GRAY_STAINED_GLASS.getDefaultState(), UPDATE_FLAGS);
                world.setBlockState(new BlockPos(x + px, y + py, z - 18), Blocks.GRAY_STAINED_GLASS.getDefaultState(), UPDATE_FLAGS);
            }
        }
        fill(world, x - 4, y, z - 20, x + 4, y, z - 15, Blocks.POLISHED_ANDESITE);
        fill(world, x - 2, y + 1, z - 19, x + 2, y + 1, z - 17, Blocks.DEEPSLATE_BRICKS);
        world.setBlockState(new BlockPos(x, y + 2, z - 18), Blocks.LODESTONE.getDefaultState(), UPDATE_FLAGS);
        world.setBlockState(new BlockPos(x, y + 2, z - 21), Blocks.LANTERN.getDefaultState(), UPDATE_FLAGS);

        // Roof silhouette and small crown-like parapet.
        fill(world, x - 13, y + 10, z - 24, x + 13, y + 10, z - 2, Blocks.DEEPSLATE_TILES);
        fill(world, x - 13, y + 11, z - 24, x + 13, y + 11, z - 24, Blocks.DEEPSLATE_BRICK_WALL);
        fill(world, x - 13, y + 11, z - 2, x + 13, y + 11, z - 2, Blocks.DEEPSLATE_BRICK_WALL);
        fill(world, x - 13, y + 11, z - 23, x - 13, y + 11, z - 3, Blocks.DEEPSLATE_BRICK_WALL);
        fill(world, x + 13, y + 11, z - 23, x + 13, y + 11, z - 3, Blocks.DEEPSLATE_BRICK_WALL);
    }

    private static void buildSideBuildings(ServerWorld world, int x, int y, int z) {
        // Barracks, east wing.
        fill(world, x + 13, y - 1, z - 5, x + 22, y - 1, z + 7, Blocks.SMOOTH_STONE);
        fill(world, x + 13, y + 1, z - 5, x + 13, y + 5, z + 7, Blocks.DARK_OAK_PLANKS);
        fill(world, x + 22, y + 1, z - 5, x + 22, y + 5, z + 7, Blocks.DARK_OAK_PLANKS);
        fill(world, x + 13, y + 1, z - 5, x + 22, y + 5, z - 5, Blocks.DARK_OAK_PLANKS);
        fill(world, x + 13, y + 1, z + 7, x + 22, y + 5, z + 7, Blocks.DARK_OAK_PLANKS);
        fill(world, x + 13, y + 6, z - 5, x + 22, y + 6, z + 7, Blocks.DARK_OAK_PLANKS);
        clear(world, x + 14, y, z - 4, x + 21, y + 5, z + 6);
        fill(world, x + 15, y, z - 2, x + 20, y, z + 5, Blocks.SPRUCE_PLANKS);
        for (int px : new int[]{16, 19}) {
            fill(world, x + px, y + 1, z, x + px, y + 1, z + 4, Blocks.SPRUCE_SLAB);
        }
        world.setBlockState(new BlockPos(x + 19, y, z + 2), Blocks.BARREL.getDefaultState(), UPDATE_FLAGS);

        // Records office, west wing.
        fill(world, x - 22, y - 1, z - 5, x - 13, y - 1, z + 7, Blocks.SMOOTH_STONE);
        fill(world, x - 22, y + 1, z - 5, x - 22, y + 5, z + 7, Blocks.QUARTZ_BRICKS);
        fill(world, x - 13, y + 1, z - 5, x - 13, y + 5, z + 7, Blocks.QUARTZ_BRICKS);
        fill(world, x - 22, y + 1, z - 5, x - 13, y + 5, z - 5, Blocks.QUARTZ_BRICKS);
        fill(world, x - 22, y + 1, z + 7, x - 13, y + 5, z + 7, Blocks.QUARTZ_BRICKS);
        fill(world, x - 22, y + 6, z - 5, x - 13, y + 6, z + 7, Blocks.POLISHED_DIORITE);
        clear(world, x - 21, y, z - 4, x - 14, y + 5, z + 6);
        fill(world, x - 20, y, z - 2, x - 15, y, z + 5, Blocks.SMOOTH_STONE);
        world.setBlockState(new BlockPos(x - 18, y, z), Blocks.BOOKSHELF.getDefaultState(), UPDATE_FLAGS);
        world.setBlockState(new BlockPos(x - 16, y, z), Blocks.BARREL.getDefaultState(), UPDATE_FLAGS);
    }


    private static void buildTrainingYard(ServerWorld world, int x, int y, int z) {
        // Small orientation area with a marked floor, an inspection desk and supply markers.
        fill(world, x - 12, y - 1, z + 13, x - 3, y - 1, z + 21, Blocks.POLISHED_ANDESITE);
        fill(world, x - 12, y, z + 13, x - 12, y + 2, z + 21, Blocks.DEEPSLATE_BRICKS);
        fill(world, x - 3, y, z + 13, x - 3, y + 2, z + 21, Blocks.DEEPSLATE_BRICKS);
        world.setBlockState(new BlockPos(x - 4, y, z + 15), Blocks.BARREL.getDefaultState(), UPDATE_FLAGS);
    }

    private static void buildWatchTowers(ServerWorld world, int x, int y, int z) {
        for (int sx : new int[]{-21, 21}) {
            for (int sz : new int[]{-21, 21}) {
                fill(world, x + sx - 3, y - 1, z + sz - 3, x + sx + 3, y - 1, z + sz + 3, Blocks.DEEPSLATE_BRICKS);
                fill(world, x + sx - 3, y + 1, z + sz - 3, x + sx + 3, y + 9, z + sz + 3, Blocks.DEEPSLATE_BRICKS);
                clear(world, x + sx - 2, y + 1, z + sz - 2, x + sx + 2, y + 8, z + sz + 2);
                fill(world, x + sx - 3, y + 10, z + sz - 3, x + sx + 3, y + 10, z + sz + 3, Blocks.DEEPSLATE_TILES);
                fill(world, x + sx - 3, y + 11, z + sz - 3, x + sx + 3, y + 11, z + sz + 3, Blocks.DEEPSLATE_BRICK_WALL);
                world.setBlockState(new BlockPos(x + sx, y + 2, z + sz), Blocks.LANTERN.getDefaultState(), UPDATE_FLAGS);
            }
        }
    }

    private static void buildSignalTower(ServerWorld world, int x, int y, int z) {
        int tx = x + 17;
        int tz = z - 17;
        fill(world, tx - 4, y - 1, tz - 4, tx + 4, y - 1, tz + 4, Blocks.POLISHED_DEEPSLATE);
        fill(world, tx - 4, y + 1, tz - 4, tx + 4, y + 10, tz + 4, Blocks.DEEPSLATE_BRICKS);
        clear(world, tx - 3, y + 1, tz - 3, tx + 3, y + 9, tz + 3);
        fill(world, tx - 4, y + 11, tz - 4, tx + 4, y + 11, tz + 4, Blocks.DEEPSLATE_TILES);
        fill(world, tx - 5, y + 12, tz - 5, tx + 5, y + 12, tz + 5, Blocks.DEEPSLATE_BRICK_SLAB);
        for (int py = 1; py <= 9; py++) {
            world.setBlockState(new BlockPos(tx - 3, y + py, tz),
                    Blocks.LADDER.getDefaultState().with(Properties.HORIZONTAL_FACING, Direction.EAST), UPDATE_FLAGS);
        }
        world.setBlockState(new BlockPos(tx, y + 9, tz), Blocks.LODESTONE.getDefaultState(), UPDATE_FLAGS);
        world.setBlockState(new BlockPos(tx, y + 10, tz), Blocks.LANTERN.getDefaultState(), UPDATE_FLAGS);
        world.setBlockState(new BlockPos(tx + 1, y + 9, tz), Blocks.LIGHTNING_ROD.getDefaultState(), UPDATE_FLAGS);
    }

    private static void buildUndergroundLevel(ServerWorld world, int x, int floorY, int z, int level) {
        Block floor = level == 2 ? Blocks.POLISHED_ANDESITE : Blocks.POLISHED_DEEPSLATE;
        Block wall = level == 2 ? Blocks.STONE_BRICKS : Blocks.DEEPSLATE_BRICKS;
        fill(world, x - 22, floorY, z - 22, x + 22, floorY, z + 22, floor);
        fill(world, x - 22, floorY + 1, z - 22, x + 22, floorY + 6, z - 22, wall);
        fill(world, x - 22, floorY + 1, z + 22, x + 22, floorY + 6, z + 22, wall);
        fill(world, x - 22, floorY + 1, z - 22, x - 22, floorY + 6, z + 22, wall);
        fill(world, x + 22, floorY + 1, z - 22, x + 22, floorY + 6, z + 22, wall);
        fill(world, x - 22, floorY + 7, z - 22, x + 22, floorY + 7, z + 22, Blocks.DEEPSLATE_TILES);
        clear(world, x - 21, floorY + 1, z - 21, x + 21, floorY + 6, z + 21);

        // Main cross-corridor and simple room divisions.
        fill(world, x - 1, floorY + 1, z - 20, x + 1, floorY + 3, z + 20, Blocks.AIR);
        fill(world, x - 18, floorY + 1, z - 1, x + 18, floorY + 3, z + 1, Blocks.AIR);
        fill(world, x - 12, floorY + 1, z - 20, x - 12, floorY + 5, z - 4, wall);
        fill(world, x + 12, floorY + 1, z + 4, x + 12, floorY + 5, z + 20, wall);

        if (level == 1) {
            fill(world, x - 18, floorY + 1, z - 18, x - 14, floorY + 1, z - 14, Blocks.SMOOTH_STONE);
            fill(world, x + 14, floorY + 1, z + 14, x + 18, floorY + 1, z + 18, Blocks.SMOOTH_STONE);
            world.setBlockState(new BlockPos(x - 17, floorY + 1, z - 17), Blocks.BARREL.getDefaultState(), UPDATE_FLAGS);
            world.setBlockState(new BlockPos(x + 17, floorY + 1, z + 17), Blocks.CRAFTING_TABLE.getDefaultState(), UPDATE_FLAGS);
            for (int px : new int[]{-16, -8, 8, 16}) {
                world.setBlockState(new BlockPos(x + px, floorY + 6, z), Blocks.LANTERN.getDefaultState(), UPDATE_FLAGS);
            }
        } else if (level == 2) {
            fill(world, x - 20, floorY + 1, z - 18, x - 14, floorY + 4, z - 14, Blocks.BOOKSHELF);
            fill(world, x + 14, floorY + 1, z - 18, x + 20, floorY + 4, z - 14, Blocks.BOOKSHELF);
            fill(world, x + 13, floorY + 1, z + 12, x + 20, floorY + 1, z + 18, Blocks.DARK_OAK_PLANKS);
            world.setBlockState(new BlockPos(x - 15, floorY + 1, z - 12), Blocks.LECTERN.getDefaultState(), UPDATE_FLAGS);
            world.setBlockState(new BlockPos(x + 16, floorY + 1, z - 12), Blocks.BARREL.getDefaultState(), UPDATE_FLAGS);
            world.setBlockState(new BlockPos(x + 17, floorY + 1, z + 15), Blocks.CARTOGRAPHY_TABLE.getDefaultState(), UPDATE_FLAGS);
            for (int px : new int[]{-17, -9, 9, 17}) {
                world.setBlockState(new BlockPos(x + px, floorY + 6, z), Blocks.LANTERN.getDefaultState(), UPDATE_FLAGS);
            }
        } else {
            fill(world, x - 9, floorY + 1, z - 9, x + 9, floorY + 1, z + 9, Blocks.POLISHED_BLACKSTONE);
            fill(world, x - 5, floorY + 2, z - 5, x + 5, floorY + 2, z + 5, Blocks.DEEPSLATE_BRICKS);
            world.setBlockState(new BlockPos(x, floorY + 2, z), Blocks.LODESTONE.getDefaultState(), UPDATE_FLAGS);
            fill(world, x - 17, floorY + 1, z - 18, x - 14, floorY + 3, z - 14, Blocks.BARREL);
            fill(world, x + 14, floorY + 1, z + 14, x + 17, floorY + 3, z + 17, Blocks.BARREL);
            for (int px : new int[]{-16, -8, 8, 16}) {
                world.setBlockState(new BlockPos(x + px, floorY + 6, z), Blocks.SOUL_LANTERN.getDefaultState(), UPDATE_FLAGS);
            }
        }
    }

    private static void buildLiftShaft(ServerWorld world, int x, int y, int z) {
        // A visible vertical access shaft links the courtyard to all three underground levels.
        clear(world, x - 1, y - 1, z - 1, x + 1, y - 31, z + 1);
        fill(world, x + 2, y - 31, z - 1, x + 2, y + 1, z + 1, Blocks.DEEPSLATE_BRICKS);
        for (int py = -31; py <= 0; py++) {
            world.setBlockState(new BlockPos(x + 1, y + py, z),
                    Blocks.LADDER.getDefaultState().with(Properties.HORIZONTAL_FACING, Direction.WEST), UPDATE_FLAGS);
        }
        // A low railing makes the opening legible from the courtyard.
        fill(world, x - 2, y, z - 2, x + 2, y, z - 2, Blocks.IRON_BARS);
        fill(world, x - 2, y, z + 2, x + 2, y, z + 2, Blocks.IRON_BARS);
        fill(world, x - 2, y, z - 1, x - 2, y, z + 1, Blocks.IRON_BARS);
        fill(world, x + 2, y, z - 1, x + 2, y, z + 1, Blocks.IRON_BARS);
    }

    private static void addInteriorDetails(ServerWorld world, int x, int y, int z) {
        // A few visual anchors make the different levels feel occupied rather than like empty cubes.
        world.setBlockState(new BlockPos(x - 8, y - 8, z - 8), Blocks.BARREL.getDefaultState(), UPDATE_FLAGS);
        world.setBlockState(new BlockPos(x + 8, y - 8, z - 8), Blocks.CRAFTING_TABLE.getDefaultState(), UPDATE_FLAGS);
        world.setBlockState(new BlockPos(x - 8, y - 19, z + 8), Blocks.BOOKSHELF.getDefaultState(), UPDATE_FLAGS);
        world.setBlockState(new BlockPos(x + 8, y - 19, z + 8), Blocks.BARREL.getDefaultState(), UPDATE_FLAGS);
        world.setBlockState(new BlockPos(x - 8, y - 30, z - 8), Blocks.LODESTONE.getDefaultState(), UPDATE_FLAGS);
        world.setBlockState(new BlockPos(x + 8, y - 30, z - 8), Blocks.SOUL_LANTERN.getDefaultState(), UPDATE_FLAGS);
    }

    private static void clear(ServerWorld world, int x1, int y1, int z1, int x2, int y2, int z2) {
        fill(world, x1, y1, z1, x2, y2, z2, Blocks.AIR);
    }

    private static void fill(ServerWorld world, int x1, int y1, int z1, int x2, int y2, int z2, Block block) {
        BlockState state = block.getDefaultState();
        int minX = Math.min(x1, x2), maxX = Math.max(x1, x2);
        int minY = Math.min(y1, y2), maxY = Math.max(y1, y2);
        int minZ = Math.min(z1, z2), maxZ = Math.max(z1, z2);
        for (int px = minX; px <= maxX; px++) {
            for (int py = minY; py <= maxY; py++) {
                for (int pz = minZ; pz <= maxZ; pz++) {
                    world.setBlockState(new BlockPos(px, py, pz), state, UPDATE_FLAGS);
                }
            }
        }
    }
}
