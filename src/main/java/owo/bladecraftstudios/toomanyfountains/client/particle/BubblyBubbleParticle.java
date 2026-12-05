package owo.bladecraftstudios.toomanyfountains.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;

public class BubblyBubbleParticle extends TextureSheetParticle {
    protected BubblyBubbleParticle(ClientLevel level, double x, double y, double z,
                                   double xd, double yd, double zd, SpriteSet sprites) {
        super(level, x, y, z, xd, yd, zd);
        this.gravity = -0.025F;
        this.friction = 0.96F;
        this.yd = 0.04D + (this.random.nextDouble() * 0.02D);
        this.lifetime = 45 + this.random.nextInt(25);
        this.quadSize *= 0.85F;
        this.pickSprite(sprites);
    }

    @Override
    public void tick() {
        super.tick();
        this.xd += Math.sin(this.age * 0.25D) * 0.002D;
        this.zd += Math.cos(this.age * 0.25D) * 0.002D;

        if (this.age > this.lifetime - 10) {
            this.alpha = Math.max(0.0F, (this.lifetime - this.age) / 10.0F);
        }
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level,
                                       double x, double y, double z,
                                       double xd, double yd, double zd) {
            return new BubblyBubbleParticle(level, x, y, z, xd, yd, zd, this.sprites);
        }
    }
}
