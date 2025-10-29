package CC.$.Q$Q;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

//import CC.$.Q$Q_LMNt.Byt$Q;
//import CC.$.Q$Q_LMNt.Q$Byt;
import java.util.Collection;

public interface Byt1$1 //extends Byt$Q,Q$Byt
{
	/*
	Clas_Rap Class=Init_StRt_Nd(Byt$Byt.class,
		Clas_Rap.class);
	/*Dep ?done*/

	@Lin_DclAr
	byte Byt1$1(byte In);
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void Bytg1$1(
			byte[] From,
			byte[] To)
		{
			for(int IndX=0;
				IndX<From.length;
				IndX+=1)
			{
				To[IndX]=(Byt1$1(
				From[IndX]));
			}
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No)
			default byte[] Bytg1$1(
				byte... In)
			{
				byte[] Out=new byte[In.length];
				Bytg1$1(In,Out);

				return Out;
			}
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void Bytg1$1(
			Iterable<Byte> From,
			Collection<Byte> To)
		{
			for(byte In:From)
			{To.add(Byt1$1(In));}
		}
}