package utilities;

import redis.clients.jedis.Jedis;

public class RedisHelper {
    private static final String REDIS_HOST = "localhost";
    private static final int REDIS_PORT = 6379;
    
    public static Jedis getJedis() {
        return new Jedis(REDIS_HOST, REDIS_PORT);
    }
    
    public static void saveSessionToken(String username, String token) {
        try (Jedis jedis = getJedis()) {
            jedis.setex("session:" + username, 3600, token); // 1 hour expiry
            System.out.println(" Session token saved to Redis for: " + username);
        } catch (Exception e) {
            System.out.println(" Redis error: " + e.getMessage());
        }
    }
    
    public static String getSessionToken(String username) {
        try (Jedis jedis = getJedis()) {
            String token = jedis.get("session:" + username);
            System.out.println(" Retrieved session token from Redis for: " + username);
            return token;
        } catch (Exception e) {
            System.out.println(" Redis error: " + e.getMessage());
            return null;
        }
    }
    
    public static void cacheTestData(String key, String data) {
        try (Jedis jedis = getJedis()) {
            jedis.setex("testdata:" + key, 1800, data); // 30 minutes expiry
            System.out.println(" Test data cached in Redis: " + key);
        } catch (Exception e) {
            System.out.println(" Redis caching error: " + e.getMessage());
        }
    }
}