package CC.$.Q$Q;

import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;
//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Meth_Rap.Try_Get_Meth;

//import CC.$.Q$Q_LMNt.Point$Q;
//import CC.$.Q$Q_LMNt.Q$Point;
import static java.lang.reflect.Array.newInstance;
import java.util.Collection;
import java.util.List;

public interface Point1$1<In_Typ,Out_Typ> //extends
//	Point$Q<In_Typ>,
//	Q$Point<Out_Typ>
{
//	Clas_Rap Class=Init_StRt_Nd(Point1$1.class,
//		Clas_Rap.class
//	);/*Dep ?done*/

	@Lin_DclAr
	Out_Typ Point1$1(In_Typ In);
//		@Override
//		default String BAs_IO_Meth_NAm()
//		{return "Point1$1";}
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void Proc(List<Out_Typ> List,int IndX,int Nd)
		{
			for(;IndX<Nd
				;IndX+=1)
			{List.set(IndX,Point1$1((In_Typ)List.get(IndX)));}
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No)
			default void Proc_StRt(List<Out_Typ> List,int StRt)
			{Proc(List,StRt,List.size());}
			@Lin_DclAr @Neds_Ovrid(NEds=No)
			default void Proc_Nd(List<Out_Typ> List,int Nd)
			{Proc(List,0,Nd);}
				@Lin_DclAr @Neds_Ovrid(NEds=No)
				default void Proc(List<Out_Typ> List)
				{Proc_StRt(List,0);}
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default <In extends In_Typ,Out extends Out_Typ>void Pointg1$1(
			In[] From,
			Out[] To)
		{
			for(int IndX=0;
				IndX<From.length;
				IndX+=1)
			{
				To[IndX]=
				(Out)Point1$1(From[IndX]);
			}
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No)
			default <In extends In_Typ,Out extends Out_Typ>Out[] Pointg1$1(
				In[] From,
				Class<Out> Typ)
			{
				Out[] Out=(Out[])newInstance(Typ,From.length);

				Pointg1$1(From,Out);

				return Out;
			}
//				@Lin_DclAr @Neds_Ovrid(NEds=No)
//				default <In extends In_Typ>Out_Typ[] Pointg1$1_List(In[] In)
//				{return Pointg1$1_List(In,Get_Out_Typ());}
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default <In extends In_Typ,Out extends Out_Typ>void Pointg1$1(Iterable<In> From,Collection<Out> To){for(In In:From){To.add((Out)Point1$1(In));}}
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default <In extends In_Typ,Out extends Out_Typ>void Pointg1$1(List<In> From,List<Out> To)
		{
			for(In In:From)
			{To.add((Out)Point1$1(In));}
		}
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default <In extends In_Typ,Out extends Out_Typ>void Pointg1$1(In[] From,Collection<Out> To)
		{
			for(In In:From)
			{To.add((Out)Point1$1(In));}
		}
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default <In extends In_Typ,Out extends Out_Typ>void Pointg1$1(Collection<In> From,Out[] To)
		{
			int IndX=0;
			for(In Item:From)
			{
				To[IndX]=(Out)Point1$1(Item);

				IndX+=1;
			}
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No)
			default <In extends In_Typ,Out extends Out_Typ>Out[] Pointg1$1(Collection<In> From,Class<Out> Out_Typ)
			{
				Out[] Out=(Out[])newInstance(Out_Typ);
				Pointg1$1(From,Out);

				return Out;
			}
}