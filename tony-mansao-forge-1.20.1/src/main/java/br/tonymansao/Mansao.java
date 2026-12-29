package br.tonymansao;

import net.minecraft.core.*;
import net.minecraft.server.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;

public class Mansao {
    private static ServerLevel mundo;
    private static BlockPos o;

    private static void caixa(int x1, int y1, int z1, int x2, int y2, int z2, BlockState estado) {
        for (BlockPos p : BlockPos.betweenClosed(o.offset(x1, y1, z1), o.offset(x2, y2, z2))) mundo.setBlock(p, estado, 2);
    }
    private static void caixa(int x1, int y1, int z1, int x2, int y2, int z2, Block b) {
        caixa(x1, y1, z1, x2, y2, z2, b.defaultBlockState());
    }

    public static void construir(ServerPlayer jogador) {
        mundo = jogador.serverLevel();
        o = jogador.blockPosition().offset(0, 0, 4);
        caixa(-12, 0, 0, 12, 9, 28, Blocks.AIR);
        caixa(-12, -1, 0, 12, -1, 28, Blocks.GRASS_BLOCK);
        // muro
        caixa(-12, 0, 0, 12, 2, 0, Blocks.STONE_BRICKS);
        caixa(-12, 0, 28, 12, 2, 28, Blocks.STONE_BRICKS);
        caixa(-12, 0, 0, -12, 2, 28, Blocks.STONE_BRICKS);
        caixa(12, 0, 0, 12, 2, 28, Blocks.STONE_BRICKS);
        caixa(-1, 0, 0, 1, 2, 0, Blocks.AIR);
        // piscina
        caixa(-10, -2, 3, -5, -2, 8, Blocks.SEA_LANTERN);
        caixa(-10, -1, 3, -5, -1, 8, Blocks.WATER);
        // casa
        caixa(-8, -1, 12, 8, 5, 24, Blocks.WHITE_CONCRETE);
        caixa(-7, 0, 13, 7, 4, 23, Blocks.AIR);
        caixa(-8, 5, 12, 8, 5, 12, Blocks.BLACK_CONCRETE);
        caixa(-6, 1, 12, -3, 3, 12, Blocks.LIGHT_BLUE_STAINED_GLASS);
        caixa(3, 1, 12, 6, 3, 12, Blocks.LIGHT_BLUE_STAINED_GLASS);
        caixa(-1, 0, 12, 1, 3, 12, Blocks.AIR);
        for (int x : new int[]{-4, 3}) caixa(x, 5, 18, x, 5, 18, Blocks.SEA_LANTERN);
        // porão
        caixa(-8, -8, 13, 8, -2, 24, Blocks.DEEPSLATE_BRICKS);
        caixa(-7, -7, 14, 7, -3, 23, Blocks.AIR);
        caixa(-7, -1, 13, 7, -1, 23, Blocks.DARK_OAK_PLANKS);
        BlockState escada = Blocks.DEEPSLATE_BRICK_STAIRS.defaultBlockState().setValue(StairBlock.FACING, Direction.NORTH);
        for (int i = 0; i < 7; i++) {
            int z = 14 + i;
            if (i < 6) caixa(5, -7, z, 6, -2 - i, z, Blocks.DEEPSLATE_BRICKS);
            if (i > 0) caixa(5, -i, z, 6, -1, z, Blocks.AIR);
            caixa(5, -1 - i, z, 6, -1 - i, z, escada);
        }
        caixa(-6, -6, 23, 0, -5, 23, Blocks.BLACK_STAINED_GLASS);
        caixa(-7, -7, 14, -7, -7, 14, Blocks.SOUL_LANTERN);
        caixa(3, -7, 23, 3, -7, 23, Blocks.SOUL_LANTERN);

        TonyEntity tony = TonyMod.TONY.get().create(mundo);
        if (tony == null) return;
        tony.moveTo(o.getX() + 0.5, o.getY(), o.getZ() + 9.5, 180F, 0F);
        tony.setPorao(o.offset(5, -7, 21));
        mundo.addFreshEntity(tony);
    }
}
