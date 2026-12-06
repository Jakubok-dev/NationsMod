package me.jakubok.nationsmod.map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import me.jakubok.nationsmod.collection.Colour;
import me.jakubok.nationsmod.collection.Pair;
import me.jakubok.nationsmod.collection.TerritoryShape;
import me.jakubok.nationsmod.geometry.Point;
import me.jakubok.nationsmod.registries.LegalOrganisationRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.biome.Biome;

public class MapStorage {
    protected Map<BlockPos, Colour> blockLayer = new HashMap<>();
    public Map<UUID, TerritoryShape> client_shapes = new HashMap<>();
    public LegalOrganisationRegistry client_orgs = new LegalOrganisationRegistry();
    public HashMap<UUID, List<List<Point>>> triangulations = new HashMap<>();

    public void renderBlockLayer(WorldAccess world, int blockx, int blockz) {
        final int blockHeight = world.getTopY(Heightmap.Type.MOTION_BLOCKING, blockx, blockz) - 1;
        Biome biome = world.getBiome(new BlockPos(blockx, blockHeight, blockz)).value();
        Block block = world.getBlockState(new BlockPos(blockx, blockHeight, blockz)).getBlock();

        Colour colour;
        if (block == Blocks.GRASS_BLOCK) {
            colour = new Colour(biome.getGrassColorAt((double)blockx + 0.5d, (double)blockz + 0.5d));
        }
        else if (block == Blocks.WATER) {
            colour = new Colour(biome.getWaterColor());
        } else {
            colour = new Colour(block.getDefaultMapColor().color);
        }
        double shadeFactor = (((double)blockHeight + 64d) / (double)(62 + 64));
        colour.changeTheShade(shadeFactor);
        this.blockLayer.put(new BlockPos(blockx, 64, blockz), colour);
    }

    public Colour theColourAt(BlockPos pos) {
        Colour colour = this.blockLayer.getOrDefault(pos, new Colour(0));
        return colour;
    }
}
