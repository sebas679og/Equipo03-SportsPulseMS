package com.sportspulse.fixtures.config.properties;

/** Configurable timeouts for the web client. */
public interface WebClientTimeoutProperties {
  /**
   * Gets the base URL for the web client.
   *
   * @return the base URL for the web client
   */
  String getBaseUrl();

  /**
   * Gets the connection timeout for the web client.
   *
   * @return the connection timeout in milliseconds
   */
  long getConnectTimeoutMs();

  /**
   * Gets the read timeout for the web client.
   *
   * @return the read timeout in milliseconds
   */
  long getReadTimeoutMs();

  /**
   * Gets the write timeout for the web client.
   *
   * @return the write timeout in milliseconds
   */
  long getWriteTimeoutMs();

  /**
   * Gets the memory size configured for the web client.
   *
   * @return the memory size in megabytes
   */
  int getMemorySize();
}
