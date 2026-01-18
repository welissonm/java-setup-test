package br.com.rndevelopers.core.model;

import java.time.LocalDate;
import java.util.Objects;

public class User {

  private String id;
  private String name;
  private String userName;
  private String avatar;
  private LocalDate createdAt;

  public String getId() {
    return this.id;
  }

  public String getName() {
    return this.name;
  }

  public String getUserName() {
    return this.userName;
  }

  public String getAvatar() {
    return this.avatar;
  }

  public LocalDate getCreatedAt() {
    return this.createdAt;
  }

  protected boolean canEqual(final User other) {
    return Objects.equals(this.getId(), other.getId())
        || Objects.equals(this.getUserName(), other.getUserName());
  }

  @Override
  public boolean equals(final Object obj) {
    if (obj == this) {
      return true;
    }
    if (!(obj instanceof User)) {
      return false;
    }
    final User other = (User) obj;
    return this.canEqual(other);
  }

  @Override
  public int hashCode() {
    return Objects.hash(this.id, this.userName);
  }
}
