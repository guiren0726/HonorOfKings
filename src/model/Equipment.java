package model;

public class Equipment {
			
			private String equipmentId;
			private String equipmentName;
			private int attackBonus;
			private int defenceBonus;
			
			public Equipment(String equipmentId, String equipmentName, int attackBonus, int defenceBonus) {
				this.equipmentId = equipmentId;
				this.equipmentName = equipmentName;
				this.attackBonus = attackBonus;
				this.defenceBonus = defenceBonus;
			}
			
		public String getEquipmentName() {
			return equipmentName;
		}
		public String getEquipmentId() {
			return equipmentId;
		}
		public int getAttackBonus() {
			return attackBonus;
		}
		public int getDefenceBonus() {
			return defenceBonus;
		}
}
