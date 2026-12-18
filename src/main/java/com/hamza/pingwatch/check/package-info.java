/**
 * Checks: pinging each monitor's URL and recording the result.
 * <p>
 * Will hold the scheduled job that runs every minute, the check result saved
 * in Postgres, and the {@code GET /monitors/{id}/history} endpoint (lessons 3-4).
 */
package com.hamza.pingwatch.check;
